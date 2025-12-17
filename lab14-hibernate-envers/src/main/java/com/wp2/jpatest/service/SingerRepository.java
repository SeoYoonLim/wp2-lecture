package com.wp2.jpatest.service;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.wp2.jpatest.entities.Singer;

public interface SingerRepository extends CrudRepository<Singer, Long> {
	
	List<Singer> findByFirstName(String firstName);
	List<Singer> findByFirstNameAndLastName(String firstName, String lastName);

}
