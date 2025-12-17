package com.wp2.springdatajpatest.entity;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

import org.hibernate.envers.RevisionEntity;
import org.hibernate.envers.RevisionNumber;
import org.hibernate.envers.RevisionTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@RevisionEntity(CustomRevisionEntityListener.class)
@Table(name = "revision_history")
@NoArgsConstructor
@Getter
@Setter
public class CustomRevisionEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@RevisionNumber
	private Long revisionId;
	
	@Column
	@RevisionTimestamp
	private Long updatedAt;
	
	@Column
	private Long adminId;
	
	public LocalDateTime getUpdatedAt() {
		return LocalDateTime.ofInstant(Instant.ofEpochMilli(updatedAt), ZoneId.systemDefault());
	}
}
