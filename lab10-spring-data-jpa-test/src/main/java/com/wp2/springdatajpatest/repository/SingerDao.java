package com.wp2.springdatajpatest.repository;

import java.util.List;

import com.wp2.springdatajpatest.entities.Album;
import com.wp2.springdatajpatest.entities.Singer;

public interface SingerDao {

	public List<Singer> findAll();
	public List<Singer> findAllByNativeQuery();
	public List<Singer> findAllWithAlbum();
	public Singer findById(long id);
	public List<Singer> findAllByCriteriaQuery(String firstName, String lastName);
	public Singer save(Singer singer);
	public Singer update(Singer singer);
	public void delete(Singer singer);
	
}
