package com.wp2.springdatajpatest.repository;

import java.util.List;
import java.util.Set;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wp2.springdatajpatest.entity.Post;

public interface PostRepository extends JpaRepository<Post, Long>, JpaSpecificationExecutor<Post> {
	
	List<Post> findByTitleContains(String title);

	@Query(value = "SELECT DISTINCT p FROM Post p JOIN FETCH p.replies r WHERE p.title LIKE %:title%")
	List<Post> findDistinctByTitleContainsFetchJoin(@Param("title") String title);

	@Query(value = "SELECT p FROM Post p JOIN FETCH p.replies r WHERE p.title LIKE %:title%")
	Set<Post> findByTitleContainsFetchJoin(@Param("title") String title);

	@EntityGraph(attributePaths = {"replies"})
	@Query(value = "SELECT DISTINCT p FROM Post p WHERE p.title LIKE %:title%")
	List<Post> findDistinctByTitleContainsEntityGraph(@Param("title") String title);

	@EntityGraph(attributePaths = {"replies"})
	@Query(value = "SELECT p FROM Post p WHERE p.title LIKE %:title%")
	Set<Post> findByTitleContainsEntityGraph(@Param("title") String title);
	
	default List<Post> findByTitleOrContentSpecification(String keyword) {
		return findAll(Specification.where(PostSpecification.likeTitle(keyword))
						.or(PostSpecification.likeContent(keyword)));
	}

}
