package com.wp2.springdatajpatest.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wp2.springdatajpatest.entities.Singer;

public interface SingerRepository extends JpaRepository<Singer, Long> {

	List<Singer> findByFirstName(String firstName);
	List<Singer> findByFirstNameAndLastName(String firstName, String lastName);

	@Query(name = Singer.FIND_ALL_WITH_ALBUM)
	List<Singer> findAllWithAlbum();
	
	@Query(name = Singer.FIND_BY_ID)
	Singer findByIdWithAlbum(@Param("id") Long id);
		
	@Query(value = "SELECT id, first_name as firstName, last_name as lastName, birth_date as birthDate, version FROM singer", nativeQuery = true)
	List<Singer> findAllByNativeQuery();
	
}
