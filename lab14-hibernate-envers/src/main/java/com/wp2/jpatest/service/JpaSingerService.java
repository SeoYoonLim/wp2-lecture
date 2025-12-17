package com.wp2.jpatest.service;

import java.util.List;

import com.wp2.jpatest.entities.Singer;

public interface JpaSingerService {

	List<Singer> findAll();
	List<Singer> findByFirstName(String firstName);
	List<Singer> findByFirstNameAndLastName(String firstName, String lastName);
	Singer findById(Long id);
	
}
