package com.wp2.webboard.board.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.wp2.webboard.board.service.ArticleDO;
import com.wp2.webboard.board.service.BoardService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class ViewArticleController implements Controller {

	@Autowired
	private BoardService boardService;

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) {
		String viewName = null;
		
		String strArticleNO = request.getParameter("articleNO");
		boolean isSuccessful = (strArticleNO != null) && !strArticleNO.isBlank();
		
		if (isSuccessful) {
			ArticleDO article = new ArticleDO();
			article.setArticleNO(Integer.parseInt(strArticleNO));
			
			try {
				article = boardService.getArticle(article);
				
				if (article != null) {
					request.setAttribute("article", article);
					viewName ="board/viewArticle";						
				}
				else {
					isSuccessful = false;
				}
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		if(!isSuccessful) {
			request.setAttribute("alertMessage", "선택한 게시물이 존재하기 않습니다.");
			request.setAttribute("redirectionUrl", request.getContextPath()+ "/board/listArticles");
			viewName = "alertAndRedirect";
		}
		
		return viewName;
	}

}
