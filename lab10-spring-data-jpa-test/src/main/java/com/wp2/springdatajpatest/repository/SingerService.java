package com.wp2.springdatajpatest.repository;

import java.util.List;

import com.wp2.springdatajpatest.entities.Singer;

public interface SingerService {

	List<Singer> findAll();
	List<Singer> findByFirstName(String firstName);
	List<Singer> findByFirstNameAndLastName(String firstName, String lastName);
	List<Singer> findAllWithAlbum();
	Singer findById(Long id);

}
