package com.wp2.webboard.board.service;

import java.util.Map;

public interface BoardService {
	
	public Map<String, Object> listArticles() throws Exception;
	public Map<String, Object> listArticles(int section, int page, int articlesPerPage) throws Exception;
	public Map<String, Object> listArticles(int section, int page, int articlesPerPage, String searchType, String keyword) throws Exception;
	public ArticleDO getArticle(ArticleDO article) throws Exception;
	public int insertArticle(ArticleDO article) throws Exception;
	public int updateArticle(ArticleDO article) throws Exception;
	public java.util.List<Integer> removeArticle(ArticleDO article) throws Exception;
	public int addReply(ArticleDO article) throws Exception;

}
