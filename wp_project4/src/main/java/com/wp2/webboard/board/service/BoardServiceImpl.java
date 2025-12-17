package com.wp2.webboard.board.service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BoardServiceImpl implements BoardService {
	
	@Autowired
	private ArticleRepository articleRepository;
	
	public BoardServiceImpl() {
//		boardDAO = new BoardDAOImpl();
	}	

	@Transactional(readOnly = true)
	@Override
	public Map<String, Object> listArticles() throws Exception {
		return listArticles(1, 1, 10, null, null);
	}

	@Transactional(readOnly = true)
	@Override
	public Map<String, Object> listArticles(int section, int page, int articlesPerPage) throws Exception {
		return listArticles(section, page, articlesPerPage, null, null);
	}

	@Transactional(readOnly = true)
	@Override
	public Map<String, Object> listArticles(int section, int page, int articlesPerPage, String searchType, String keyword)
			throws Exception {

		Map<String, Object> articlePageMap = new HashMap<String, Object>();

		if (section <= 0)
			section = 1;
		if (page <= 0)
			page = 1;
		if (articlesPerPage <= 0)
			articlesPerPage = 10;

		int pageIndex = (section - 1) * 10 + (page - 1); // 0-based
		Pageable pageable = PageRequest.of(pageIndex, articlesPerPage, Sort.by(Sort.Direction.DESC, "articleNO"));

		Page<ArticleDO> articlePage;
		if (keyword != null && !keyword.isBlank() && searchType != null && !searchType.isBlank()) {
			String q = "%" + keyword.trim() + "%";
			switch (searchType) {
			case "title":
				articlePage = articleRepository.findByTitleContainingIgnoreCase(keyword.trim(), pageable);
				break;
			case "content":
				articlePage = articleRepository.findByContentContainingIgnoreCase(keyword.trim(), pageable);
				break;
			case "writer":
				articlePage = articleRepository.findByIdContainingIgnoreCase(keyword.trim(), pageable);
				break;
			default:
				articlePage = articleRepository.findAll(pageable);
			}
		} else {
			articlePage = articleRepository.findAll(pageable);
		}

		List<ArticleDO> articleList = articlePage.getContent();
		long totalArticles = articlePage.getTotalElements();

		articlePageMap.put("totalArticles", (int) totalArticles);
		articlePageMap.put("section", section);
		articlePageMap.put("page", page);
		articlePageMap.put("articleList", articleList);

		return articlePageMap;
	}

	@Transactional(readOnly = true)
	@Override
	public ArticleDO getArticle(ArticleDO article) throws Exception {
		return articleRepository.findById(article.getArticleNO()).orElse(null);
	}

	@Transactional(rollbackFor = {Exception.class})
	@Override
	public int insertArticle(ArticleDO article) throws Exception {
		// JPA에서는 PK를 직접 관리하므로, 일단 기존 방식 유지: 새 글 번호 수동 계산
		int newArticleNO = articleRepository.findMaxArticleNO() + 1;
		article.setArticleNO(newArticleNO);
		if (article.getWriteDate() == null) {
			article.setWriteDate(new Date());
		}
		ArticleDO saved = articleRepository.save(article);
		return saved != null ? saved.getArticleNO() : 0;
	}

	@Override
	public int updateArticle(ArticleDO article) throws Exception {
		ArticleDO target = articleRepository.findById(article.getArticleNO()).orElse(null);
		if (target == null) {
			return 0;
		}
		target.setTitle(article.getTitle());
		target.setContent(article.getContent());
		if (article.getImageFileName() != null && !article.getImageFileName().isBlank()) {
			target.setImageFileName(article.getImageFileName());
		}
		articleRepository.save(target);
		return 1;
	}

	@Override
	public List<Integer> removeArticle(ArticleDO article) throws Exception {
		// 계층형 삭제 대신, 선택한 글만 삭제 (간단 구현)
		if (!articleRepository.existsById(article.getArticleNO())) {
			return java.util.Collections.emptyList();
		}
		articleRepository.deleteById(article.getArticleNO());
		return java.util.Collections.singletonList(article.getArticleNO());
	}

	@Override
	public int addReply(ArticleDO article) throws Exception {
			return insertArticle(article);
	}

}
