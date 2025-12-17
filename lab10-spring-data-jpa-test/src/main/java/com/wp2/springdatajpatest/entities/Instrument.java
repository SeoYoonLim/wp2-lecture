package com.wp2.springdatajpatest.entities;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "instrument")
@RequiredArgsConstructor
@Getter
@Setter
@ToString(exclude = {"singers"})
public class Instrument {

	@Id
	@Column(name = "INSTRUMENT_ID")
	private String instrumrntId;
	
	@ManyToMany
	@JoinTable(name =" singer_instrument",
			joinColumns = @JoinColumn(name = "INSTRUMENT_ID"),
			inverseJoinColumns = @JoinColumn(name = "SINGER_ID"))
	private Set<Singer> singers;
	
}
