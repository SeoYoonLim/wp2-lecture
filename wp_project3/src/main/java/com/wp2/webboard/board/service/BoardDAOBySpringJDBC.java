package com.wp2.webboard.board.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

//@Repository
public class BoardDAOBySpringJDBC implements BoardDAO {

	private final String LIST_ARTICLES = 
/*
		"WITH RECURSIVE Hierarchy (articleNO, parentNO, title, content, imageFileName, writeDate, id, level, sort_path) AS ("
		+ " SELECT t.*, 1 AS level, CAST(LPAD(t.articleNO, 10, '0') AS VARCHAR(200)) AS sort_path"
	    + " FROM t_board t WHERE t.parentNO = 0"
	    + " UNION ALL "
	    + " SELECT t.*, h.level + 1 AS level, CAST(CONCAT(h.sort_path, '-', LPAD(t.articleNO, 10, '0')) AS VARCHAR(200)) AS sort_path"
		+ " FROM t_board t"
		+ " INNER JOIN Hierarchy h ON t.parentNO = h.articleNO )"
		+ " SELECT articleNO, parentNO, title, content, imageFileName, writeDate, id, level FROM Hierarchy"
	    + " ORDER BY sort_path"
		+ " LIMIT ? OFFSET ?";
*/
		"WITH RECURSIVE Hierarchy (articleNO, parentNO, title, content, imageFileName, writeDate, id, level, sort_path) AS ("
		+ " SELECT t.*, 1 AS level, t.articleNO AS sort_path"
	    + " FROM t_board t WHERE t.parentNO = 0"
	    + " UNION ALL "
	    + " SELECT t.*, h.level + 1 AS level, (h.sort_path - 0.1) AS sort_path"
		+ " FROM t_board t"
		+ " INNER JOIN Hierarchy h ON t.parentNO = h.articleNO )"
		+ " SELECT articleNO, parentNO, title, content, imageFileName, writeDate, id, level FROM Hierarchy"
	    + " ORDER BY sort_path DESC"
		+ " LIMIT ? OFFSET ?";
	private final String GET_ARTICLE = "SELECT * from t_board WHERE articleNO = ?";
	private final String GET_ARTICLE_HIERARCHY = 
		"WITH RECURSIVE Hierarchy (articleNO, parentNO, level) AS ("
		+ " SELECT t.articleNO, t.parentNO, 1 AS level"
		+ " FROM t_board t WHERE t.articleNO = ?"
		+ " UNION ALL"
		+ " SELECT t.articleNO, t.parentNO, h.level + 1 AS level"
		+ " FROM t_board t"
		+ " INNER JOIN Hierarchy h ON t.parentNO = h.articleNO)"
		+ " SELECT articleNO FROM Hierarchy"
		+ " ORDER BY articleNO";
	private final String GET_NEW_ARTICLE_NO = "SELECT MAX(articleNO) FROM t_board";
	private final String GET_TOTAL_ARTICLES = "SELECT COUNT(articleNO) FROM t_board";
	private final String INSERT_ARTICLE = 
		"INSERT INTO t_board(articleNO, parentNO, title, content, imageFileName, id)"
		+ " VALUES(?, ?, ?, ?, ?, ?)";
	private final String UPDATE_ARTICLE_WITH_IMAGE = 
		"UPDATE t_board SET title=?, content=?, imageFileName=? WHERE articleNO=?";
	private final String UPDATE_ARTICLE = 
		"UPDATE t_board SET title=?, content=? WHERE articleNO=?";
	private final String DELETE_ARTICLE = "DELETE FROM t_board WHERE articleNO=?";
	private final String DELETE_ARTICLE_HIERARCHY = 
		"DELETE FROM t_board WHERE articleNO IN ( " + GET_ARTICLE_HIERARCHY + " )";
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Override
	public List<ArticleDO> selectArticles(int limit, int offset) throws Exception {
		return jdbcTemplate.query(
				LIST_ARTICLES, 
				new ArticleRowMapperWithLevel(), 
				limit, 
				offset);
	}
	
	@Override
	public ArticleDO selectArticle(ArticleDO article) throws Exception {
		return jdbcTemplate.queryForObject(
				GET_ARTICLE, 
				new ArticleRowMapper(), 
				article.getArticleNO());
	}

	@Override
	public int getNewArticleNO() throws Exception {
		return jdbcTemplate.queryForObject(
				GET_NEW_ARTICLE_NO, 
				Integer.class) + 1;
	}
	
	@Override
	public int getTotalArticles() throws Exception {
		return jdbcTemplate.queryForObject(
				GET_TOTAL_ARTICLES, 
				Integer.class);
	}

	@Override
	public List<Integer> selectArticleHierarchy(ArticleDO article) throws Exception {
		return jdbcTemplate.queryForList(
				GET_ARTICLE_HIERARCHY, 
				Integer.class, 
				article.getArticleNO());
	}
	
	@Override
	public int insertArtcle(ArticleDO article) throws Exception {
		return jdbcTemplate.update(
				INSERT_ARTICLE,
				article.getArticleNO(),
				article.getParentNO(),
				article.getTitle(),
				article.getContent(),
				article.getImageFileName(),
				article.getId());
	}

	@Override
	public int updateArticle(ArticleDO article) throws Exception {
		int result = 0;
		
		String imageFileName = article.getImageFileName();
		if (imageFileName != null && !imageFileName.isBlank()) {
			result = jdbcTemplate.update(
						UPDATE_ARTICLE_WITH_IMAGE,
						article.getTitle(),
						article.getContent(),
						imageFileName,
						article.getArticleNO());
		}
		else {
			result = jdbcTemplate.update(
					UPDATE_ARTICLE,
					article.getTitle(),
					article.getContent(),
					article.getArticleNO());
		}
		
		return result;
	}

	@Override
	public int deleteArticle(ArticleDO article) throws Exception {
		return jdbcTemplate.update(
				DELETE_ARTICLE, 
				article.getArticleNO());
	}

	@Override
	public int deleteArticleHierarchy(ArticleDO article) throws Exception {
		return jdbcTemplate.update(
				DELETE_ARTICLE_HIERARCHY, 
				article.getArticleNO());
	}

}
