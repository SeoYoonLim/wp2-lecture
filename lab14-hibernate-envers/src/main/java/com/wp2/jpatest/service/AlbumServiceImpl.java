package com.wp2.jpatest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wp2.jpatest.entities.Album;
import com.wp2.jpatest.entities.Singer;

@Service("albumService")
@Transactional
public class AlbumServiceImpl implements AlbumService {

	@Autowired
	private AlbumRepository albumRepository;
	
	@Transactional(readOnly = true)
	@Override
	public List<Album> findBySinger(Singer singer) {
		return albumRepository.findBySinger(singer);
	}

	@Transactional(readOnly = true)
	@Override
	public List<Album> findByTitle(String title) {
		return albumRepository.findByTitle(title);
	}

}
