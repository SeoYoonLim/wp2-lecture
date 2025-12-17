package com.wp2.hibernatetest.repository;

import java.util.List;

import com.wp2.hibernatetest.entities.Album;
import com.wp2.hibernatetest.entities.Singer;

public interface SingerDao {

	public List<Singer> findAll();
	public List<Singer> findAllWithAlbum();
	public Singer findById(long id);
	public Singer save(Singer singer);
	public Singer update(Singer singer);
	public void delete(Singer singer);
	
}
