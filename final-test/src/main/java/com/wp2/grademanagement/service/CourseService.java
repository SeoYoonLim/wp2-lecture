package com.wp2.grademanagement.service;

import com.wp2.grademanagement.entity.Course;

import java.util.List;

public interface CourseService {
	List<Course> getAllCourses();
	Course getCourseById(Long id);
	Course getCourseByCode(String courseCode);
	Course createCourse(Course course);
	Course updateCourse(Long id, Course course);
	void deleteCourse(Long id);
}

