package com.wp2.grademanagement.service;

import com.wp2.grademanagement.entity.Student;

import java.util.List;

public interface StudentService {
	List<Student> getAllStudents();
	Student getStudentById(Long id);
	Student getStudentByStudentNumber(String studentNumber);
	Student createStudent(Student student);
	Student updateStudent(Long id, Student student);
	void deleteStudent(Long id);
}

