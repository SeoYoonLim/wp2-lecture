package com.wp2.grademanagement.dto;

import java.util.List;

public class StudentDto {
	
	private Long studentId;
	private String studentNumber;
	private String name;
	private String email;
	private List<GradeDto> grades;
	private Integer totalScore;
	private Double averageScore;
	private String gradeLetter;
	
	public StudentDto() {
	}
	
	public Long getStudentId() {
		return studentId;
	}
	
	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	
	public String getStudentNumber() {
		return studentNumber;
	}
	
	public void setStudentNumber(String studentNumber) {
		this.studentNumber = studentNumber;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public List<GradeDto> getGrades() {
		return grades;
	}
	
	public void setGrades(List<GradeDto> grades) {
		this.grades = grades;
	}
	
	public Integer getTotalScore() {
		return totalScore;
	}
	
	public void setTotalScore(Integer totalScore) {
		this.totalScore = totalScore;
	}
	
	public Double getAverageScore() {
		return averageScore;
	}
	
	public void setAverageScore(Double averageScore) {
		this.averageScore = averageScore;
	}
	
	public String getGradeLetter() {
		return gradeLetter;
	}
	
	public void setGradeLetter(String gradeLetter) {
		this.gradeLetter = gradeLetter;
	}
}

