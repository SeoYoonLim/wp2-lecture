package com.wp2.jpatest.entities;

import static jakarta.persistence.GenerationType.IDENTITY;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "singer")
@NamedQueries({
	@NamedQuery(name = "Singer.findAll",
			query = "select s from Singer s"),
	@NamedQuery(name = "Singer.findById",
			query = "select distinct s from Singer s " +
					  "left join fetch s.albums a " +
					  "left join fetch s.instruments i " +
					  "where s.id = :id"),
	@NamedQuery(name = "Singer.findAllWithAlbum",
			query = "select distinct s from Singer s " +
					  "left join fetch s.albums a " +
					  "left join fetch s.instruments i")
})
@Getter
@Setter
public class Singer {
	
	public static final String FIND_ALL = "Singer.findAll";
	public static final String FIND_ALL_WITH_ALBUM = "Singer.findAllWithAlbum";
	public static final String FIND_SINGER_BY_ID = "Singer.findById";
	
	@Id
	@GeneratedValue(strategy = IDENTITY)
	@Column(name = "ID")
	private Long id;
	
	@Column(name = "FIRST_NAME")
	private String firstName;

	@Column(name = "LAST_NAME")
	private String lastName;
	
	@Temporal(TemporalType.DATE)
	@Column(name = "BIRTH_DATE")
	private Date birthDate;

//	@OneToMany(mappedBy = "singer", cascade = CascadeType.ALL, orphanRemoval = true, 
//	fetch = FetchType.EAGER)
	@OneToMany(mappedBy = "singer", cascade = CascadeType.ALL, orphanRemoval = true)
	private Set<Album> albums = new HashSet<>();

//	@ManyToMany(fetch = FetchType.EAGER)
	@ManyToMany
	@JoinTable(name = "singer_instrument",
				 joinColumns = @JoinColumn(name = "SINGER_ID"),
				 inverseJoinColumns = @JoinColumn(name = "INSTRUMENT_ID"))
	private Set<Instrument> instruments = new HashSet<>();

	@Version
	@Column(name = "VERSION")
	private int version;
	
	public void addAlbum(Album album) {
		album.setSinger(this);
		this.albums.add(album);
	}
	
	public void removeAlbum(Album album) {
//		album.setSinger(null);
		this.albums.remove(album);
	}
		
	public void addInstrument(Instrument instrument) {
		this.instruments.add(instrument);
	}

	@Override
	public String toString() {
		return "Singer [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", birthDate=" + birthDate
				+ ", version=" + version + "]";
	}	
	
}
