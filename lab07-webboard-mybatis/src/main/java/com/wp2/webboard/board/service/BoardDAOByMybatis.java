package com.wp2.webboard.board.service;

import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class BoardDAOByMybatis implements BoardDAO {

	@Autowired
	private SqlSessionTemplate sqlSession;
	
	@Override
	public List<ArticleDO> selectArticles(int limit, int offset) throws Exception {
		return sqlSession.selectList("BoardMapper.listArticles", new BoardPagingParams(limit, offset));
	}
	
	@Override
	public ArticleDO selectArticle(ArticleDO article) throws Exception {
		return sqlSession.selectOne("BoardMapper.getArticle", article);
	}

	@Override
	public List<Integer> selectArticleHierarchy(ArticleDO article) throws Exception {
		return sqlSession.selectList("BoardMapper.getArticleHierarchy", article);
	}
	
	@Override
	public int getNewArticleNO() throws Exception {
		return (int)sqlSession.selectOne("BoardMapper.getNewArtcleNO");
	}
	
	@Override
	public int getTotalArticles() throws Exception {
		return (int)sqlSession.selectOne("BoardMapper.getTotalArticles");
	}

	@Override
	public int insertArtcle(ArticleDO article) throws Exception {
		return sqlSession.insert("BoardMapper.insertArticle", article);
	}

	@Override
	public int updateArticle(ArticleDO article) throws Exception {
		int result = 0;
		
//		String imageFileName = article.getImageFileName();
//		if (imageFileName != null && !imageFileName.isBlank()) {
//			result = sqlSession.update(
//					"BoardMapper.updateArticleWithImage", article);
//		}
//		else {
//			result = sqlSession.update(
//					"BoardMapper.updateArticle", article);
//		}

		result = sqlSession.update("BoardMapper.updateArticle", article);

		return result;
	}

	@Override
	public int deleteArticle(ArticleDO article) throws Exception {
		return sqlSession.update(
				"BoardMapper.deleteArticle", article);
	}

	@Override
	public int deleteArticleHierarchy(ArticleDO article) throws Exception {
		return sqlSession.update(
				"BoardMapper.deleteArticleHierarchy", article);
	}

}
