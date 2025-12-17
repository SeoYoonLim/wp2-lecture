package com.wp2.webboard.board.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wp2.webboard.board.mapper.BoardMapper2;

@Service
@Transactional
public class BoardServiceImpl implements BoardService {

// for JDBC / Spring JDBC / Mybatis using SQL Mapper XML
//	@Autowired
//	private BoardDAO boardDAO;

// for Mybatis	
	@Autowired
//	private BoardMapper boardDAO;		// only Mapper Interface
	private BoardMapper2 boardDAO;		// SQL Mapper XML + Mapper Interface
	
	@Transactional(readOnly = true)
	@Override
	public Map<String, Object> listArticles() throws Exception {
		return listArticles(0, 0, 0);
	}

	@Transactional(readOnly = true)
	@Override
	public Map<String, Object> listArticles(int section, int page, int articlesPerPage) throws Exception {
//		long startTime = System.currentTimeMillis();
		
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
		
//			articleList = boardDAO.selectArticles(limit, offset);
			// for Mybatis	
			articleList = boardDAO.selectArticles(new BoardPagingParams(limit, offset));
		}
		
		articlePageMap.put("totalArticles", totalArticles);
		articlePageMap.put("section", section);
		articlePageMap.put("page", page);
		articlePageMap.put("articleList", articleList);
		
//		long elapsedTime = System.currentTimeMillis() - startTime;
//		System.out.println("[전후 처리] 처리시간 : " + elapsedTime + " msec");
		
		return articlePageMap;
	}

	@Transactional(readOnly = true)
	@Override
	public ArticleDO getArticle(ArticleDO article) throws Exception {
		return boardDAO.selectArticle(article);
	}

	@Transactional(rollbackFor = {Exception.class})
	@Override
	public int insertArticle(ArticleDO article) throws Exception {
		int newArticleNO = boardDAO.getNewArticleNO();
		article.setArticleNO(newArticleNO);
//		boardDAO.insertArticle(article);
//		throw new Exception("tx test");
		return (boardDAO.insertArticle(article) == 1 ? newArticleNO : 0);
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
