package com.wp2.jpatest.service;

import java.util.List;

import com.wp2.jpatest.entities.Singer;

public interface SingerService {

	List<Singer> findAll();
	List<Singer> findAllWithAlbums();
	List<Singer> findAllByNativeQuery();
	List<Singer> findByCriteriaQuery(String firstName, String lastName);
	Singer findById(Long id);
	Singer save(Singer singer);
	Singer update(Singer singer);
	void delete(Singer singer);
	
}
