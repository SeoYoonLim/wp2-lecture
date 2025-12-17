package com.wp2.webboard.board.service;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class ArticleRowMapperWithLevel implements RowMapper<ArticleDO> {

	@Override
	public ArticleDO mapRow(ResultSet rs, int rowNum) throws SQLException {
		ArticleDO article = new ArticleDO();
		
		article.setArticleNO(rs.getInt("ARTICLENO"));
		article.setParentNO(rs.getInt("PARENTNO"));
		article.setTitle(rs.getString("TITLE"));
		article.setContent(rs.getString("CONTENT"));
		article.setImageFileName(rs.getString("IMAGEFILENAME"));
		article.setWriteDate(rs.getDate("WRITEDATE"));
		article.setId(rs.getString("ID"));
		article.setLevel(rs.getInt("LEVEL"));

		return article;
	}

}
