package com.wp2.jpatest.service;

import java.util.List;

import com.wp2.jpatest.entities.Album;
import com.wp2.jpatest.entities.Singer;

public interface AlbumService {

	List<Album> findBySinger(Singer singer);
	List<Album> findByTitle(String title);

}
