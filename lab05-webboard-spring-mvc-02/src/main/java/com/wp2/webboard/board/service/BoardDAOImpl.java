package com.wp2.webboard.board.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class BoardDAOImpl implements BoardDAO {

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
	
	private Connection conn = null;
	private PreparedStatement stmt = null;
	private ResultSet rs = null;
	
	@Autowired
	private DataSource dataSource;
	
	private void connect() throws NamingException, SQLException {
//		Context envContext = (Context)(new InitialContext()).lookup("java:/comp/env");
//		DataSource dataSource = (DataSource)envContext.lookup("jdbc/h2");
		
		conn =  dataSource.getConnection();
	}
	
	private void disconnect() throws SQLException {
		if (rs != null) {
			rs.close();
			rs = null;
		}
		if (stmt != null) {
			stmt.close();
			stmt = null;
		}
		if (conn != null) {
			conn.close();
			conn = null;
		}
	}

	private ArticleDO mapRow(ResultSet rs, boolean withLevel) throws SQLException {
		ArticleDO article = new ArticleDO();
		
		article.setArticleNO(rs.getInt("ARTICLENO"));
		article.setParentNO(rs.getInt("PARENTNO"));
		article.setTitle(rs.getString("TITLE"));
		article.setContent(rs.getString("CONTENT"));
		article.setImageFileName(rs.getString("IMAGEFILENAME"));
		article.setWriteDate(rs.getDate("WRITEDATE"));
		article.setId(rs.getString("ID"));
		if (withLevel)
			article.setLevel(rs.getInt("LEVEL"));

		return article;
	}
	
	@Override
	public List<ArticleDO> selectArticles(int limit, int offset) throws Exception {
		List<ArticleDO> articleList = null;
		
		try {
			connect();
			
			stmt = conn.prepareStatement(LIST_ARTICLES);
			stmt.setInt(1, limit);
			stmt.setInt(2, offset);
			
			rs = stmt.executeQuery();
			
			if (rs.isBeforeFirst()) {
				articleList = new ArrayList<ArticleDO>();
				while (rs.next()) {
					articleList.add(mapRow(rs, true));
				}
			}
		} catch (NamingException | SQLException e) {
			throw e;
		} finally {
			disconnect();
		}
		
		return articleList;
	}
	
	@Override
	public ArticleDO selectArticle(ArticleDO article) throws Exception {
		ArticleDO result = null;
		
		try {
			connect();
			
			stmt = conn.prepareStatement(GET_ARTICLE);
			stmt.setInt(1, article.getArticleNO());
			
			rs = stmt.executeQuery();
			
			if (rs.next()) {
				result = mapRow(rs, false);
			}
		} catch (NamingException | SQLException e) {
			throw e;
		} finally {
			disconnect();
		}
		
		return result;
	}

	@Override
	public int getNewArticleNO() throws Exception {
		int result = 0;
		
		try {
			connect();
			
			stmt = conn.prepareStatement(GET_NEW_ARTICLE_NO);
			
			rs = stmt.executeQuery();
			
			if (rs.next()) {
				result = rs.getInt(1) + 1;
			}
		} catch (NamingException | SQLException e) {
			throw e;
		} finally {
			disconnect();
		}
		
		return result;
	}
	
	@Override
	public int getTotalArticles() throws Exception {
		int result = 0;
		
		try {
			connect();
			
			stmt = conn.prepareStatement(GET_TOTAL_ARTICLES);
			
			rs = stmt.executeQuery();
			
			if (rs.next()) {
				result = rs.getInt(1);
			}
		} catch (NamingException | SQLException e) {
			throw e;
		} finally {
			disconnect();
		}
		
		return result;
	}
	
	@Override
	public int insertArtcle(ArticleDO article) throws Exception {
		int result = 0;
		
		try {
			connect();
			
			stmt = conn.prepareStatement(INSERT_ARTICLE);
			stmt.setInt(1, article.getArticleNO());
			stmt.setInt(2, article.getParentNO());
			stmt.setString(3, article.getTitle());
			stmt.setString(4, article.getContent());
			stmt.setString(5, article.getImageFileName());
			stmt.setString(6, article.getId());
			
			result = stmt.executeUpdate();
		} catch (NamingException | SQLException e) {
			throw e;
		} finally {
			disconnect();
		}
		
		return result;	
	}

	@Override
	public int updateArticle(ArticleDO article) throws Exception {
		int result = 0;
		
		String sql = UPDATE_ARTICLE;
		String imageFileName = article.getImageFileName();
		if (imageFileName != null && !imageFileName.isBlank())
			sql = UPDATE_ARTICLE_WITH_IMAGE;
		else imageFileName = null;
		
		try {
			connect();
			
			stmt = conn.prepareStatement(sql);
			stmt.setString(1, article.getTitle());
			stmt.setString(2, article.getContent());
			if (imageFileName != null) {
				stmt.setString(3, imageFileName);
				stmt.setInt(4, article.getArticleNO());
			}
			else {
				stmt.setInt(3, article.getArticleNO());
			}
			
			result = stmt.executeUpdate();
		} catch (NamingException | SQLException e) {
			throw e;
		} finally {
			disconnect();
		}
		
		return result;	
	}

	@Override
	public int deleteArticle(ArticleDO article) throws Exception {
		int result = 0;
		
		try {
			connect();
			
			stmt = conn.prepareStatement(DELETE_ARTICLE);
			stmt.setInt(1, article.getArticleNO());
			
			result = stmt.executeUpdate();
		} catch (NamingException | SQLException e) {
			throw e;
		} finally {
			disconnect();
		}
		
		return result;	
	}

	@Override
	public int deleteArticleHierarchy(ArticleDO article) throws Exception {
		int result = 0;
		
		try {
			connect();
			
			stmt = conn.prepareStatement(DELETE_ARTICLE_HIERARCHY);
			stmt.setInt(1, article.getArticleNO());
			
			result = stmt.executeUpdate();
		} catch (NamingException | SQLException e) {
			throw e;
		} finally {
			disconnect();
		}
		
		return result;	
	}

	@Override
	public List<Integer> selectArticleHierarchy(ArticleDO article) throws Exception {
		List<Integer> articleList = null;
		
		try {
			connect();
			
			stmt = conn.prepareStatement(GET_ARTICLE_HIERARCHY);
			stmt.setInt(1, article.getArticleNO());
			
			rs = stmt.executeQuery();
			
			if (rs.isBeforeFirst()) {
				articleList = new ArrayList<Integer>();
				while (rs.next()) {
					articleList.add(rs.getInt("articleNO"));
				}
			}
		} catch (NamingException | SQLException e) {
			throw e;
		} finally {
			disconnect();
		}
		
		return articleList;	
	}

}
