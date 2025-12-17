package com.wp2.springdatajpatest.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.history.RevisionRepository;
import org.springframework.data.repository.query.Param;

import com.wp2.springdatajpatest.entity.Post;

public interface PostRepository extends 
	JpaRepository<Post, Long>, 
	JpaSpecificationExecutor<Post>,
	RevisionRepository<Post, Long, Long> {
	
	@Query(value = "SELECT p FROM Post p JOIN FETCH p.replies")
	List<Post> findAllWithReplies();

	@Query(value = "SELECT p FROM Post p JOIN FETCH p.replies WHERE p.id = :id")
	Post findByIdWithReplies(@Param("id") Long id);

}
