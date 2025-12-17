package com.wp2.springdatajpatest.entities;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "singer")
@NoArgsConstructor
@Getter
@Setter
@ToString(exclude = {"albums", "instruments"})
@NamedQueries({
	@NamedQuery(name = "Singer.findAll",
			query = "select distinct s from Singer s"),
	@NamedQuery(name = "Singer.findAllWithAlbum",
			query = "select distinct s from Singer s " +
					"left join fetch s.albums a " +
					"left join fetch s.instruments i"),
	@NamedQuery(name = "Singer.findById",
	query = "select distinct s from Singer s " +
			"left join fetch s.albums a " +
			"left join fetch s.instruments i " +
			"where s.id = :id")
})
@SqlResultSetMapping(
	name = "singerResult",
	entities = @EntityResult(
		entityClass = Singer.class,
		fields = {
			@FieldResult(name = "id", column = "id"),
			@FieldResult(name = "firstName", column = "first_name"),
			@FieldResult(name = "lastName", column = "last_name"),
			@FieldResult(name = "birthDate", column = "birth_date"),
			@FieldResult(name = "version", column = "version")
		}
	)
)
@NamedNativeQuery(
	name = "Singer.findAllByNativeQuery",
	query = "SELECT id, first_name, last_name, birth_date, version FROM singer",
	resultSetMapping = "singerResult"
)
public class Singer {
	
	public static final String FIND_ALL = "Singer.findAll";
	public static final String FIND_ALL_BY_NATIVE_QUERY = "Singer.findAllByNativeQuery";
	public static final String FIND_BY_ID = "Singer.findById";
	public static final String FIND_ALL_WITH_ALBUM = "Singer.findAllWithAlbum";
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID")
	private long id;

	@Column(name = "FIRST_NAME")
	private String firstName;
	
	@Column(name = "LAST_NAME")
	private String lastName;
	
	@Temporal(TemporalType.DATE)
	@Column(name = "BIRTH_DATE")
	private Date birthDate;
	
	@Version
	@Column(name = "VERSION")
	private int version;
	
	@OneToMany(mappedBy = "singer", 
			cascade = CascadeType.ALL, orphanRemoval = true)
	private Set<Album> albums;
	
	@ManyToMany
	@JoinTable(name =" singer_instrument",
			joinColumns = @JoinColumn(name = "SINGER_ID"),
			inverseJoinColumns = @JoinColumn(name = "INSTRUMENT_ID"))
	private Set<Instrument> instruments;
	
	public void addAlbum(Album album) {
		if (albums == null) {
			albums = new HashSet<Album>();
		}
		if (album != null) {
			album.setSinger(this);
			albums.add(album);
		}
	}
	
	public void removeAlbum(Album album) {
		if (albums != null) {
			for (Album a : albums) {
				if (a.getId() == album.getId()) {
					albums.remove(a);
					break;
				}
			}
		}
	}
		
}
