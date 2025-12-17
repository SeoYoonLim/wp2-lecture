package com.wp2.grademanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "grades", uniqueConstraints = {
	@UniqueConstraint(columnNames = {"student_id", "course_id"})
})
public class Grade {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "grade_id")
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "student_id", nullable = false)
	private Student student;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "course_id", nullable = false)
	private Course course;
	
	@Column(nullable = false)
	private Integer score; // 점수 (0-100)
	
	// 계산된 필드 (총점, 평균, 등급은 서비스에서 계산)
	@Transient
	private Integer totalScore;
	
	@Transient
	private Double averageScore;
	
	@Transient
	private String gradeLetter; // A, B, C, D, F
	
	public Grade() {
	}
	
	public Grade(Long id, Student student, Course course, Integer score) {
		this.id = id;
		this.student = student;
		this.course = course;
		this.score = score;
	}
	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public Student getStudent() {
		return student;
	}
	
	public void setStudent(Student student) {
		this.student = student;
	}
	
	public Course getCourse() {
		return course;
	}
	
	public void setCourse(Course course) {
		this.course = course;
	}
	
	public Integer getScore() {
		return score;
	}
	
	public void setScore(Integer score) {
		this.score = score;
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

