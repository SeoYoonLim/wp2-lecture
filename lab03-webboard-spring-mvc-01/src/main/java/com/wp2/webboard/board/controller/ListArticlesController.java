package com.wp2.webboard.board.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.wp2.webboard.board.service.BoardService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component("listArticlesController")
public class ListArticlesController implements Controller {
	
	@Autowired
	private BoardService boardService;
	
	@Value("${board.articlesPerPage}")
	private int articlesPerPage;
	@Value("${board.pagesPerSection}")
	private int pagesPerSection;

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) {
		String viewName = null;
		
		String _section = request.getParameter("section");
		String _page = request.getParameter("page");
		
		int section = (_section != null && !_section.isBlank()) ? Integer.parseInt(_section) : 1;
		int page = (_page != null && !_page.isBlank()) ? Integer.parseInt(_page) : 1;
		
		try {
			Map<String, Object> articlePageMap = 
				boardService.listArticles(section, page, articlesPerPage);
//			System.out.println("Article Page Map: " + articlePageMap);
			
			request.setAttribute("articlePageMap", articlePageMap);
			
			request.setAttribute("articlesPerPage", articlesPerPage);
			request.setAttribute("pagesPerSection", pagesPerSection);
			
			viewName = "board/listArticles";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return viewName;
	}

}
