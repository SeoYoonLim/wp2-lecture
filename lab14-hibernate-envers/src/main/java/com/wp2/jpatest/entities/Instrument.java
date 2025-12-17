package com.wp2.jpatest.entities;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "instrument")
@Getter
@Setter
public class Instrument {

	@Id
	@Column(name = "INSTRUMENT_ID")
	private String instrumentId;

	@ManyToMany
	@JoinTable(name = "singer_instrument",
				 joinColumns = @JoinColumn(name = "INSTRUMENT_ID"),
				 inverseJoinColumns = @JoinColumn(name = "SINGER_ID"))
	private Set<Singer> singers = new HashSet<>();

	@Override
	public String toString() {
		return "Instrument [instrumentId=" + instrumentId + "]";
	}
	
}
