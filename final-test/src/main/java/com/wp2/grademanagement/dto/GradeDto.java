package com.wp2.grademanagement.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class GradeDto {
	
	private Long gradeId;
	
	@NotNull(message = "학생을 선택해주세요.")
	private Long studentId;
	
	@NotNull(message = "과목을 선택해주세요.")
	private Long courseId;
	
	@NotNull(message = "점수를 입력해주세요.")
	@Min(value = 0, message = "점수는 0점 이상이어야 합니다.")
	@Max(value = 100, message = "점수는 100점 이하여야 합니다.")
	private Integer score;
	
	// 표시용 필드
	private String studentNumber;
	private String studentName;
	private String courseCode;
	private String courseName;
	private Integer totalScore;
	private Double averageScore;
	private String gradeLetter;
	
	public GradeDto() {
	}
	
	public Long getGradeId() {
		return gradeId;
	}
	
	public void setGradeId(Long gradeId) {
		this.gradeId = gradeId;
	}
	
	public Long getStudentId() {
		return studentId;
	}
	
	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	
	public Long getCourseId() {
		return courseId;
	}
	
	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}
	
	public Integer getScore() {
		return score;
	}
	
	public void setScore(Integer score) {
		this.score = score;
	}
	
	public String getStudentNumber() {
		return studentNumber;
	}
	
	public void setStudentNumber(String studentNumber) {
		this.studentNumber = studentNumber;
	}
	
	public String getStudentName() {
		return studentName;
	}
	
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	
	public String getCourseCode() {
		return courseCode;
	}
	
	public void setCourseCode(String courseCode) {
		this.courseCode = courseCode;
	}
	
	public String getCourseName() {
		return courseName;
	}
	
	public void setCourseName(String courseName) {
		this.courseName = courseName;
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

