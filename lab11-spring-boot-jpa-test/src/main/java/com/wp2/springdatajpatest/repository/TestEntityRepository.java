package com.wp2.springdatajpatest.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wp2.springdatajpatest.entity.TestEntity;

public interface TestEntityRepository extends JpaRepository<TestEntity, Long> {

	Page<TestEntity> findByTestValueStartsWith(String prefix, Pageable pageable);
	
	@Query(value = "SELECT t FROM TestEntity t WHERE t.testValue LIKE :prefix%",
			countQuery = "SELECT COUNT(t) FROM TestEntity t WHERE t.testValue LIKE :prefix%")
	Page<TestEntity> findByTestValueStartsWithByJPQL(@Param("prefix") String prefix, Pageable pageable);
	
	@Query(value = "SELECT * FROM TE_TABLE WHERE TEST_VALUE LIKE :prefix%",
			countQuery = "SELECT COUNT(*) FROM TE_TABLE WHERE TEST_VALUE LIKE :prefix%",
			nativeQuery = true)
	Page<TestEntity> findByTestValueStartsWithByNativeQuery(@Param("prefix") String prefix, Pageable pageable);
	
}
