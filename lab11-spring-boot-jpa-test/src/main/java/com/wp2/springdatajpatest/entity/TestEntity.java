package com.wp2.springdatajpatest.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "TE_TABLE")
@NoArgsConstructor
@Getter
@Setter
@ToString
public class TestEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "TEST_VALUE")
	private String testValue;
	
	@Column(name = "CREATED_AT", updatable = false)
	private LocalDateTime createdAt;
	
	public TestEntity(String testValue) {
		this.testValue = testValue;
	}
	
	@PrePersist
	public void handlePrePersist() {
		this.createdAt = LocalDateTime.now();
	}

}
