package com.wp2.grademanagement.service;

import com.wp2.grademanagement.dto.GradeDto;
import com.wp2.grademanagement.dto.StudentDto;
import com.wp2.grademanagement.entity.Course;
import com.wp2.grademanagement.entity.Grade;
import com.wp2.grademanagement.entity.Student;
import com.wp2.grademanagement.repository.CourseRepository;
import com.wp2.grademanagement.repository.GradeRepository;
import com.wp2.grademanagement.repository.StudentRepository;

import java.util.ArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

@Service
@Transactional
public class GradeServiceImpl implements GradeService {
	
	private static final Logger log = LoggerFactory.getLogger(GradeServiceImpl.class);
	
	private final GradeRepository gradeRepository;
	private final StudentRepository studentRepository;
	private final CourseRepository courseRepository;
	
	public GradeServiceImpl(GradeRepository gradeRepository,
	                      StudentRepository studentRepository,
	                      CourseRepository courseRepository) {
		this.gradeRepository = gradeRepository;
		this.studentRepository = studentRepository;
		this.courseRepository = courseRepository;
	}
	
	@Override
	public GradeDto createGrade(GradeDto gradeDto) {
		// 중복 체크
		if (gradeRepository.existsByStudentIdAndCourseId(gradeDto.getStudentId(), gradeDto.getCourseId())) {
			throw new IllegalArgumentException("이미 해당 과목의 성적이 등록되어 있습니다.");
		}
		
		Student student = studentRepository.findById(gradeDto.getStudentId())
			.orElseThrow(() -> new IllegalArgumentException("학생을 찾을 수 없습니다."));
		
		Course course = courseRepository.findById(gradeDto.getCourseId())
			.orElseThrow(() -> new IllegalArgumentException("과목을 찾을 수 없습니다."));
		
		Grade grade = new Grade();
		grade.setStudent(student);
		grade.setCourse(course);
		grade.setScore(gradeDto.getScore());
		
		// Student의 grades 리스트에 추가하여 양방향 관계 유지
		if (student.getGrades() == null) {
			student.setGrades(new ArrayList<>());
		}
		student.getGrades().add(grade);
		
		Grade savedGrade = gradeRepository.save(grade);
		return convertToDto(savedGrade);
	}
	
	@Override
	public GradeDto updateGrade(Long gradeId, GradeDto gradeDto) {
		Grade grade = gradeRepository.findById(gradeId)
			.orElseThrow(() -> new IllegalArgumentException("성적을 찾을 수 없습니다."));
		
		grade.setScore(gradeDto.getScore());
		Grade updatedGrade = gradeRepository.save(grade);
		return convertToDto(updatedGrade);
	}
	
	@Override
	public void deleteGrade(Long gradeId) {
		Grade grade = gradeRepository.findById(gradeId)
			.orElseThrow(() -> new IllegalArgumentException("성적을 찾을 수 없습니다."));
		
		// Student와 Course 참조 저장
		Student student = grade.getStudent();
		Course course = grade.getCourse();
		
		// 양방향 관계에서 명시적으로 제거하고 저장
		if (student != null && student.getGrades() != null) {
			student.getGrades().removeIf(g -> g.getId() != null && g.getId().equals(gradeId));
			studentRepository.saveAndFlush(student); // 변경사항 즉시 반영
		}
		if (course != null && course.getGrades() != null) {
			course.getGrades().removeIf(g -> g.getId() != null && g.getId().equals(gradeId));
			courseRepository.saveAndFlush(course); // 변경사항 즉시 반영
		}
		
		// Grade 삭제
		gradeRepository.delete(grade);
		gradeRepository.flush(); // 즉시 DB에 반영
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<StudentDto> getAllStudentsWithGrades() {
		List<Student> students = studentRepository.findAllWithGrades();
		// 모든 과목 가져오기
		List<Course> allCourses = courseRepository.findAll();
		
		return students.stream()
			.map(student -> convertStudentToDtoWithAllCourses(student, allCourses))
			.collect(Collectors.toList());
	}
	
	@Override
	@Transactional(readOnly = true)
	public Page<StudentDto> getAllStudentsWithGrades(String keyword, Pageable pageable) {
		// 키워드가 있으면 검색, 없으면 전체 조회
		String searchKeyword = (keyword != null && !keyword.trim().isEmpty()) ? keyword.trim() : null;
		
		// 모든 학생 조회 (검색 조건 적용)
		List<Student> allStudents;
		if (searchKeyword != null) {
			allStudents = studentRepository.findAllWithGradesByKeyword(searchKeyword);
		} else {
			allStudents = studentRepository.findAllWithGrades();
		}
		
		// 모든 과목 가져오기
		List<Course> allCourses = courseRepository.findAll();
		
		// DTO 변환
		List<StudentDto> allStudentDtos = allStudents.stream()
			.map(student -> convertStudentToDtoWithAllCourses(student, allCourses))
			.collect(Collectors.toList());
		
		// 페이지네이션 적용
		int start = (int) pageable.getOffset();
		int end = Math.min((start + pageable.getPageSize()), allStudentDtos.size());
		List<StudentDto> pageContent = allStudentDtos.subList(start, end);
		
		return new PageImpl<>(pageContent, pageable, allStudentDtos.size());
	}
	
	@Override
	@Transactional(readOnly = true)
	public StudentDto getStudentGrades(Long studentId) {
		Student student = studentRepository.findById(studentId)
			.orElseThrow(() -> new IllegalArgumentException("학생을 찾을 수 없습니다."));
		return convertStudentToDto(student);
	}
	
	@Override
	@Transactional(readOnly = true)
	public StudentDto getStudentGradesByUserId(Long userId) {
		Student student = studentRepository.findByUserId(userId)
			.orElseThrow(() -> new IllegalArgumentException("학생을 찾을 수 없습니다."));
		return convertStudentToDto(student);
	}
	
	@Override
	@Transactional(readOnly = true)
	public com.wp2.grademanagement.entity.Grade getGradeById(Long gradeId) {
		return gradeRepository.findById(gradeId)
			.orElseThrow(() -> new IllegalArgumentException("성적을 찾을 수 없습니다."));
	}
	
	@Override
	public String calculateGrade(Double average) {
		if (average == null) {
			return "F";
		}
		if (average >= 90) return "A";
		if (average >= 80) return "B";
		if (average >= 70) return "C";
		if (average >= 60) return "D";
		return "F";
	}
	
	@Override
	public Integer calculateTotalScore(List<GradeDto> grades) {
		if (grades == null || grades.isEmpty()) {
			return 0;
		}
		return grades.stream()
			.mapToInt(g -> g.getScore() != null ? g.getScore() : 0)
			.sum();
	}
	
	@Override
	public Double calculateAverageScore(List<GradeDto> grades) {
		if (grades == null || grades.isEmpty()) {
			return 0.0;
		}
		int total = calculateTotalScore(grades);
		return (double) total / grades.size();
	}
	
	private GradeDto convertToDto(Grade grade) {
		GradeDto dto = new GradeDto();
		dto.setGradeId(grade.getId());
		dto.setStudentId(grade.getStudent().getId());
		dto.setCourseId(grade.getCourse().getId());
		dto.setScore(grade.getScore());
		dto.setStudentNumber(grade.getStudent().getStudentNumber());
		dto.setStudentName(grade.getStudent().getName());
		dto.setCourseCode(grade.getCourse().getCourseCode());
		dto.setCourseName(grade.getCourse().getCourseName());
		return dto;
	}
	
	private StudentDto convertStudentToDto(Student student) {
		List<GradeDto> gradeDtos = student.getGrades().stream()
			.map(this::convertToDto)
			.collect(Collectors.toList());
		
		Integer totalScore = calculateTotalScore(gradeDtos);
		Double averageScore = calculateAverageScore(gradeDtos);
		String gradeLetter = calculateGrade(averageScore);
		
		// 각 성적에 총점, 평균, 등급 설정
		gradeDtos.forEach(g -> {
			g.setTotalScore(totalScore);
			g.setAverageScore(averageScore);
			g.setGradeLetter(gradeLetter);
		});
		
		StudentDto dto = new StudentDto();
		dto.setStudentId(student.getId());
		dto.setStudentNumber(student.getStudentNumber());
		dto.setName(student.getName());
		dto.setEmail(student.getEmail());
		dto.setGrades(gradeDtos);
		dto.setTotalScore(totalScore);
		dto.setAverageScore(averageScore);
		dto.setGradeLetter(gradeLetter);
		return dto;
	}
	
	private StudentDto convertStudentToDtoWithAllCourses(Student student, List<Course> allCourses) {
		// 학생의 성적을 과목 코드로 매핑
		Map<String, GradeDto> gradeMap = student.getGrades().stream()
			.map(this::convertToDto)
			.collect(Collectors.toMap(
				GradeDto::getCourseCode,
				g -> g,
				(existing, replacement) -> existing
			));
		
		// 모든 과목에 대해 GradeDto 생성 (성적이 없으면 빈 GradeDto)
		List<GradeDto> allGradeDtos = new ArrayList<>();
		for (Course course : allCourses) {
			GradeDto gradeDto = gradeMap.get(course.getCourseCode());
			if (gradeDto == null) {
				// 성적이 없는 과목도 표시하기 위해 빈 GradeDto 생성
				gradeDto = new GradeDto();
				gradeDto.setCourseCode(course.getCourseCode());
				gradeDto.setCourseName(course.getCourseName());
				gradeDto.setScore(null); // 점수 없음
			}
			allGradeDtos.add(gradeDto);
		}
		
		// 총점과 평균은 실제 성적이 있는 것만 계산
		List<GradeDto> existingGrades = student.getGrades().stream()
			.map(this::convertToDto)
			.filter(g -> g.getScore() != null)
			.collect(Collectors.toList());
		
		Integer totalScore = calculateTotalScore(existingGrades);
		Double averageScore = calculateAverageScore(existingGrades);
		String gradeLetter = calculateGrade(averageScore);
		
		// 각 성적에 총점, 평균, 등급 설정
		allGradeDtos.forEach(g -> {
			g.setTotalScore(totalScore);
			g.setAverageScore(averageScore);
			g.setGradeLetter(gradeLetter);
		});
		
		StudentDto dto = new StudentDto();
		dto.setStudentId(student.getId());
		dto.setStudentNumber(student.getStudentNumber());
		dto.setName(student.getName());
		dto.setEmail(student.getEmail());
		dto.setGrades(allGradeDtos);
		dto.setTotalScore(totalScore);
		dto.setAverageScore(averageScore);
		dto.setGradeLetter(gradeLetter);
		return dto;
	}
}

