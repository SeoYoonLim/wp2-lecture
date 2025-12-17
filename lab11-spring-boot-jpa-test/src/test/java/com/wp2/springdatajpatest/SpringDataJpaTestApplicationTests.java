package com.wp2.springdatajpatest;

import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;

import com.wp2.springdatajpatest.entity.TestEntity;
import com.wp2.springdatajpatest.repository.PostRepository;
import com.wp2.springdatajpatest.repository.TestEntityRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
class SpringDataJpaTestApplicationTests {
	
	@Autowired
	TestEntityRepository testRepository;
	
	@Autowired
	PostRepository postRepository;
	
	@BeforeEach
	public void setup() {
		testRepository.deleteAll();
		for (int index=0; index<250; index++) {
			testRepository.save(new TestEntity(UUID.randomUUID() + "+" + index));
		}
	}

	@Test
	public void testFindByUsingPagingQuery() {
//		Pageable pageable = PageRequest.of(0, 10, Sort.by(Direction.ASC, "id"));
//		Page<TestEntity> testEntities = testRepository.findAll(pageable);
//		log.info("전체 페이지 수: " + testEntities.getTotalPages());
//		log.info("현재 페이지 번호: " + testEntities.getPageable().getPageNumber());
//		log.info("페이지별 크기: " + testEntities.getPageable().getPageSize());
//		log.info("조건이 일치하는 항목 수: " + testEntities.getTotalElements());
//
//		testEntities.forEach(entity -> log.info(entity.toString()));

		for (int page=0; page<2; page++) {
			Pageable pageable = PageRequest.of(page, 10, Sort.by(Direction.ASC, "id"));
//			Page<TestEntity> testEntities = testRepository.findByTestValueStartsWith("a", pageable);
//			Page<TestEntity> testEntities = testRepository.findByTestValueStartsWithByJPQL("a", pageable);
			Page<TestEntity> testEntities = testRepository.findByTestValueStartsWithByNativeQuery("a", pageable);
			log.info("전체 페이지 수: " + testEntities.getTotalPages());
			log.info("현재 페이지 번호: " + testEntities.getPageable().getPageNumber());
			log.info("페이지별 크기: " + testEntities.getPageable().getPageSize());
			log.info("조건이 일치하는 항목 수: " + testEntities.getTotalElements());
			
			testEntities.forEach(entity -> log.info(entity.toString()));
		}
	}

}
