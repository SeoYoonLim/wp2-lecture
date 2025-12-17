package com.wp2.springdatajpatest.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wp2.springdatajpatest.entity.PostAudit;

public interface PostAuditRepository extends JpaRepository<PostAudit, Long> {
	
	@Query(value = "SELECT p FROM PostAudit p JOIN FETCH p.replies")
	List<PostAudit> findAllWithReplies();

	@Query(value = "SELECT p FROM PostAudit p JOIN FETCH p.replies WHERE p.id = :id")
	PostAudit findByIdWithReplies(@Param("id") Long id);

}
