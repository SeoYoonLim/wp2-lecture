package com.wp2.grademanagement.controller;

import com.wp2.grademanagement.dto.GradeDto;
import com.wp2.grademanagement.dto.StudentDto;
import com.wp2.grademanagement.entity.Course;
import com.wp2.grademanagement.entity.Grade;
import com.wp2.grademanagement.entity.Student;
import com.wp2.grademanagement.entity.User;
import com.wp2.grademanagement.repository.StudentRepository;
import com.wp2.grademanagement.repository.UserRepository;
import com.wp2.grademanagement.service.CourseService;
import com.wp2.grademanagement.service.GradeService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class StudentGradeController {
	
	private final GradeService gradeService;
	private final UserRepository userRepository;
	private final StudentRepository studentRepository;
	private final CourseService courseService;
	
	public StudentGradeController(GradeService gradeService,
	                             UserRepository userRepository,
	                             StudentRepository studentRepository,
	                             CourseService courseService) {
		this.gradeService = gradeService;
		this.userRepository = userRepository;
		this.studentRepository = studentRepository;
		this.courseService = courseService;
	}
	
	@GetMapping("/my-grades")
	public String myGrades(Authentication authentication, Model model) {
		String username = authentication.getName();
		User user = userRepository.findByUsername(username)
			.orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));
		
		Student student = studentRepository.findByUserId(user.getId())
			.orElseThrow(() -> new IllegalArgumentException("학생 정보를 찾을 수 없습니다."));
		
		StudentDto studentDto = gradeService.getStudentGrades(student.getId());
		// 이메일 정보 설정
		studentDto.setEmail(student.getEmail());
		
		// 모든 과목 가져오기
		List<Course> allCourses = courseService.getAllCourses();
		
		// 학생의 성적을 과목 코드로 매핑
		Map<String, GradeDto> gradeMap = studentDto.getGrades().stream()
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
			} else {
				// 각 과목별 등급 계산
				if (gradeDto.getScore() != null) {
					String courseGrade = calculateGrade((double) gradeDto.getScore());
					gradeDto.setGradeLetter(courseGrade);
				}
			}
			allGradeDtos.add(gradeDto);
		}
		
		// 총점과 평균은 실제 성적이 있는 것만 계산
		List<GradeDto> existingGrades = studentDto.getGrades().stream()
			.filter(g -> g.getScore() != null)
			.collect(Collectors.toList());
		Integer totalScore = existingGrades.stream()
			.mapToInt(g -> g.getScore() != null ? g.getScore() : 0)
			.sum();
		Double averageScore = existingGrades.isEmpty() ? 0.0 : 
			(double) totalScore / existingGrades.size();
		String gradeLetter = calculateGrade(averageScore);
		
		// StudentDto 업데이트
		studentDto.setGrades(allGradeDtos);
		studentDto.setTotalScore(totalScore);
		studentDto.setAverageScore(averageScore);
		studentDto.setGradeLetter(gradeLetter);
		
		model.addAttribute("student", studentDto);
		return "grades/my-detail";
	}
	
	private String calculateGrade(Double averageScore) {
		if (averageScore == null || averageScore < 60) return "F";
		if (averageScore < 70) return "D";
		if (averageScore < 80) return "C";
		if (averageScore < 90) return "B";
		return "A";
	}
}

