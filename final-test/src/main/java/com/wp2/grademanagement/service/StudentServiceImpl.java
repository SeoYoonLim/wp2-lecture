package com.wp2.grademanagement.service;

import com.wp2.grademanagement.entity.Student;
import com.wp2.grademanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
	
	private final StudentRepository studentRepository;
	
	public StudentServiceImpl(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<Student> getAllStudents() {
		return studentRepository.findAll();
	}
	
	@Override
	@Transactional(readOnly = true)
	public Student getStudentById(Long id) {
		return studentRepository.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("학생을 찾을 수 없습니다."));
	}
	
	@Override
	@Transactional(readOnly = true)
	public Student getStudentByStudentNumber(String studentNumber) {
		return studentRepository.findByStudentNumber(studentNumber)
			.orElseThrow(() -> new IllegalArgumentException("학생을 찾을 수 없습니다."));
	}
	
	@Override
	@Transactional
	public Student createStudent(Student student) {
		// 학번 중복 체크
		if (studentRepository.findByStudentNumber(student.getStudentNumber()).isPresent()) {
			throw new IllegalArgumentException("이미 존재하는 학번입니다.");
		}
		return studentRepository.save(student);
	}
	
	@Override
	@Transactional
	public Student updateStudent(Long id, Student student) {
		Student existing = studentRepository.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("학생을 찾을 수 없습니다."));
		
		// 학번 변경 시 중복 체크
		if (!existing.getStudentNumber().equals(student.getStudentNumber())) {
			if (studentRepository.findByStudentNumber(student.getStudentNumber()).isPresent()) {
				throw new IllegalArgumentException("이미 존재하는 학번입니다.");
			}
		}
		
		existing.setStudentNumber(student.getStudentNumber());
		existing.setName(student.getName());
		existing.setEmail(student.getEmail());
		
		return studentRepository.save(existing);
	}
	
	@Override
	@Transactional
	public void deleteStudent(Long id) {
		Student student = studentRepository.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("학생을 찾을 수 없습니다."));
		
		// 성적이 있는 경우 삭제 불가
		if (student.getGrades() != null && !student.getGrades().isEmpty()) {
			throw new IllegalArgumentException("성적이 있는 학생은 삭제할 수 없습니다.");
		}
		
		studentRepository.delete(student);
	}
}

