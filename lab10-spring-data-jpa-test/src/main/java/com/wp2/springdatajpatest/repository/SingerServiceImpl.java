package com.wp2.springdatajpatest.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.google.common.collect.Lists;
import com.wp2.springdatajpatest.entities.Singer;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class SingerServiceImpl implements SingerService {
	
	private final SingerRepository singerRepository;

	@Transactional(readOnly = true)
	@Override
	public List<Singer> findAll() {
		return Lists.newArrayList(singerRepository.findAll());
//		return singerRepository.findAllByNativeQuery();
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

	@Override
	public List<Singer> findAllWithAlbum() {
		return singerRepository.findAllWithAlbum();
	}

	@Override
	public Singer findById(Long id) {
//		return singerRepository.findById(id).get();
		return singerRepository.findByIdWithAlbum(id);
	}

}
