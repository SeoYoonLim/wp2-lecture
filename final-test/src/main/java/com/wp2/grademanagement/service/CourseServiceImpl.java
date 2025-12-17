package com.wp2.grademanagement.service;

import com.wp2.grademanagement.entity.Course;
import com.wp2.grademanagement.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
	
	private final CourseRepository courseRepository;
	
	public CourseServiceImpl(CourseRepository courseRepository) {
		this.courseRepository = courseRepository;
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<Course> getAllCourses() {
		return courseRepository.findAll();
	}
	
	@Override
	@Transactional(readOnly = true)
	public Course getCourseById(Long id) {
		return courseRepository.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("과목을 찾을 수 없습니다."));
	}
	
	@Override
	@Transactional(readOnly = true)
	public Course getCourseByCode(String courseCode) {
		return courseRepository.findByCourseCode(courseCode)
			.orElseThrow(() -> new IllegalArgumentException("과목을 찾을 수 없습니다."));
	}
	
	@Override
	@Transactional
	public Course createCourse(Course course) {
		// 과목 코드 중복 체크
		if (courseRepository.findByCourseCode(course.getCourseCode()).isPresent()) {
			throw new IllegalArgumentException("이미 존재하는 과목 코드입니다.");
		}
		return courseRepository.save(course);
	}
	
	@Override
	@Transactional
	public Course updateCourse(Long id, Course course) {
		Course existing = courseRepository.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("과목을 찾을 수 없습니다."));
		
		// 과목 코드 변경 시 중복 체크
		if (!existing.getCourseCode().equals(course.getCourseCode())) {
			if (courseRepository.findByCourseCode(course.getCourseCode()).isPresent()) {
				throw new IllegalArgumentException("이미 존재하는 과목 코드입니다.");
			}
		}
		
		existing.setCourseCode(course.getCourseCode());
		existing.setCourseName(course.getCourseName());
		
		return courseRepository.save(existing);
	}
	
	@Override
	@Transactional
	public void deleteCourse(Long id) {
		Course course = courseRepository.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("과목을 찾을 수 없습니다."));
		
		// 성적이 있는 경우 삭제 불가
		if (course.getGrades() != null && !course.getGrades().isEmpty()) {
			throw new IllegalArgumentException("성적이 있는 과목은 삭제할 수 없습니다.");
		}
		
		courseRepository.delete(course);
	}
}

