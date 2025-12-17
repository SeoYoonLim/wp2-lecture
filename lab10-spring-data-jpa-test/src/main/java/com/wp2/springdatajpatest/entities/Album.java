package com.wp2.springdatajpatest.entities;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "album")
@NoArgsConstructor
@Getter
@Setter
@ToString(exclude = {"singer"})
public class Album {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID")
	private long id;
	
	@Column(name = "TITLE")
	private String title;
	
	@Temporal(TemporalType.DATE)
	@Column(name = "RELEASE_DATE")	
	private Date releaseDate;
	
	@Version
	@Column(name = "VERSION")
	private int version;
	
	@ManyToOne
	@JoinColumn(name = "SINGER_ID")
	private Singer singer;
	
}
