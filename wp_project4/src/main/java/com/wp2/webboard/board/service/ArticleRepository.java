package com.wp2.webboard.board.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ArticleRepository extends JpaRepository<ArticleDO, Integer> {

	Page<ArticleDO> findByTitleContainingIgnoreCase(String title, Pageable pageable);

	Page<ArticleDO> findByContentContainingIgnoreCase(String content, Pageable pageable);

	Page<ArticleDO> findByIdContainingIgnoreCase(String id, Pageable pageable);

	// Custom query to get max articleNO for new article insertion
	@Query("SELECT COALESCE(MAX(a.articleNO), 0) FROM ArticleDO a")
	int findMaxArticleNO();
}


