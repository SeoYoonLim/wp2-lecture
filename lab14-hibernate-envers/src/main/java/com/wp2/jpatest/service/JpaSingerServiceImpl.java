package com.wp2.jpatest.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.google.common.collect.Lists;
import com.wp2.jpatest.entities.Singer;

@Service("jpaSingerService")
@Transactional
public class JpaSingerServiceImpl implements JpaSingerService {
	
	@Autowired
	private SingerRepository singerRepository;

	@Transactional(readOnly = true)
	@Override
	public List<Singer> findAll() {
		return Lists.newArrayList(singerRepository.findAll());
	}

	@Transactional(readOnly = true)
	@Override
	public List<Singer> findByFirstName(String firstName) {
		return singerRepository.findByFirstName(firstName);
	}

	@Transactional(readOnly = true)
	@Override
	public List<Singer> findByFirstNameAndLastName(String firstName, String lastName) {
		return singerRepository.findByFirstNameAndLastName(firstName, lastName);
	}

	@Transactional(readOnly = true)
	@Override
	public Singer findById(Long id) {
		Optional<Singer> singer = singerRepository.findById(id);
		return singer.orElse(null);
	}

}
