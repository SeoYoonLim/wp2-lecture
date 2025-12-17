package com.wp2.webboard.board.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BoardServiceImpl implements BoardService {
	
	private BoardDAO boardDAO;
	
	public BoardServiceImpl() {
		boardDAO = new BoardDAOImpl();
	}	

	@Override
	public Map<String, Object> listArticles() throws Exception {
		return listArticles(0, 0, 0);
	}

	@Override
	public Map<String, Object> listArticles(int section, int page, int articlesPerPage) throws Exception {
		Map<String, Object> articlePageMap = new HashMap<String, Object>();
		
		int totalArticles = boardDAO.getTotalArticles();		
		int limit = 0;
		int offset = 0;
		List<ArticleDO> articleList = null;

		if (totalArticles > 0) {
			if (section == 0 || page == 0) {
				limit = totalArticles;
				offset = 0;
			}
			else {
				limit = articlesPerPage;
				offset = (section-1)*articlesPerPage*10 + (page-1)*articlesPerPage; 
			}
		
			articleList = boardDAO.selectArticles(limit, offset);
		}
		
		articlePageMap.put("totalArticles", totalArticles);
		articlePageMap.put("section", section);
		articlePageMap.put("page", page);
		articlePageMap.put("articleList", articleList);
		
		return articlePageMap;
	}

	@Override
	public ArticleDO getArticle(ArticleDO article) throws Exception {
		return boardDAO.selectArticle(article);
	}

	@Override
	public int insertArticle(ArticleDO article) throws Exception {
		int newArticleNO = boardDAO.getNewArticleNO();
		article.setArticleNO(newArticleNO);
		return (boardDAO.insertArtcle(article) == 1 ? newArticleNO : 0);
	}

	@Override
	public int updateArticle(ArticleDO article) throws Exception {
		return boardDAO.updateArticle(article);
	}

	@Override
	public List<Integer> removeArticle(ArticleDO article) throws Exception {
		List<Integer> articleList = boardDAO.selectArticleHierarchy(article);
		System.out.println("article list: " + articleList);
		boardDAO.deleteArticleHierarchy(article);
		return articleList;
	}

	@Override
	public int addReply(ArticleDO article) throws Exception {
			return insertArticle(article);
	}

}
