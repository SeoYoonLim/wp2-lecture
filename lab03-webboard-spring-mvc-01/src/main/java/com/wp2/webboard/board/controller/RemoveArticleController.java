package com.wp2.webboard.board.controller;

import java.io.File;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.wp2.webboard.board.service.ArticleDO;
import com.wp2.webboard.board.service.BoardService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RemoveArticleController implements Controller {
	
	@Autowired
	private BoardService boardService;

	@Value("${board.articleImageRepo}")
	private String articleImageRepo;
	
	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) {
		String viewName = null;
		
		int articleNO = Integer.parseInt(request.getParameter("articleNO"));
		
		ArticleDO article = new ArticleDO();
		article.setArticleNO(articleNO);
		
		try {
			// remove article data from DB
			List<Integer> articleList = boardService.removeArticle(article);
			
			// remove attached files from repository
			if (articleList != null && articleList.size() > 0) {
				for (int _articleNO : articleList) {
					File imgDir = new File(articleImageRepo + File.separator + _articleNO);
					if (imgDir.exists()) {
						FileUtils.deleteDirectory(imgDir);
					}						
				}
			}

			// send response data
			request.setAttribute("alertMessage", "게시글을 삭제하였습니다.");
			request.setAttribute("redirectionUrl", request.getContextPath()+ "/board/listArticles");
			viewName = "alertAndRedirect";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return viewName;
	}

}
