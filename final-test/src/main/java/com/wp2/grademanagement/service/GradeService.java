package com.wp2.grademanagement.service;

import com.wp2.grademanagement.dto.GradeDto;
import com.wp2.grademanagement.dto.StudentDto;

import java.util.List;

public interface GradeService {
	
	// 성적 등록
	GradeDto createGrade(GradeDto gradeDto);
	
	// 성적 수정
	GradeDto updateGrade(Long gradeId, GradeDto gradeDto);
	
	// 성적 삭제
	void deleteGrade(Long gradeId);
	
	// 전체 학생 성적 목록 조회
	List<StudentDto> getAllStudentsWithGrades();
	
	// 검색 및 페이지네이션을 포함한 학생 성적 목록 조회
	org.springframework.data.domain.Page<StudentDto> getAllStudentsWithGrades(String keyword, org.springframework.data.domain.Pageable pageable);
	
	// 개별 학생 성적 상세 조회
	StudentDto getStudentGrades(Long studentId);
	
	// 학생 ID로 성적 조회 (학생 본인 조회용)
	StudentDto getStudentGradesByUserId(Long userId);
	
	// Grade ID로 조회
	com.wp2.grademanagement.entity.Grade getGradeById(Long gradeId);
	
	// 등급 계산
	String calculateGrade(Double average);
	
	// 총점 계산
	Integer calculateTotalScore(List<GradeDto> grades);
	
	// 평균 계산
	Double calculateAverageScore(List<GradeDto> grades);
}

