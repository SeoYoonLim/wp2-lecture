package com.wp2.webboard.board.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.wp2.webboard.board.service.ArticleDO;
import com.wp2.webboard.board.service.BoardPagingParams;

@Mapper
public interface BoardMapper2 {

	public int insertArticle(ArticleDO article) throws Exception;
	
	public int updateArticle(ArticleDO article) throws Exception;

	public int deleteArticle(ArticleDO article) throws Exception;
	
	public int deleteArticleHierarchy(ArticleDO article) throws Exception;
	
	public List<ArticleDO> selectArticles(BoardPagingParams boardPagingParam) throws Exception;
	
	public ArticleDO selectArticle(ArticleDO article) throws Exception;
	
	public List<Integer> selectArticleHierarchy(ArticleDO article) throws Exception;
	
	public int getNewArticleNO() throws Exception;
	
	public int getTotalArticles() throws Exception;
	
}
