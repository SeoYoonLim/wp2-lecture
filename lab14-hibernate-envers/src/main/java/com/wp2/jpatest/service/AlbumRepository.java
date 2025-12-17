package com.wp2.jpatest.service;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wp2.jpatest.entities.Album;
import com.wp2.jpatest.entities.Singer;

public interface AlbumRepository extends JpaRepository<Album, Long> {

	List<Album> findBySinger(Singer singer);
	
	@Query("select a from Album a where a.title like %:title%")
	List<Album> findByTitle(@Param("title") String title);
}
