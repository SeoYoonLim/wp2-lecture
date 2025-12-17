package com.wp2.webboard.board.service;

import java.util.List;

public interface BoardDAO {
	
	public List<ArticleDO> selectArticles(int limit, int offset) throws Exception;
	public ArticleDO selectArticle(ArticleDO article) throws Exception;
	public List<Integer> selectArticleHierarchy(ArticleDO article) throws Exception;
	public int getNewArticleNO() throws Exception;
	public int getTotalArticles() throws Exception;
	public int insertArtcle(ArticleDO article) throws Exception;
	public int updateArticle(ArticleDO article) throws Exception;
	public int deleteArticle(ArticleDO article) throws Exception;
	public int deleteArticleHierarchy(ArticleDO article) throws Exception;
	
}
