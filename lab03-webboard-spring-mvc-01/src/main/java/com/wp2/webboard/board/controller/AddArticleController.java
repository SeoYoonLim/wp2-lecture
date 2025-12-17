package com.wp2.webboard.board.controller;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.wp2.webboard.board.service.ArticleDO;
import com.wp2.webboard.board.service.BoardService;
import com.wp2.webboard.member.service.MemberDO;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AddArticleController implements Controller {

	@Autowired
	private BoardService boardService;

	@Value("${board.articleImageRepo}")
	private String articleImageRepo;
	
	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) {
		String viewName = null;
				
		request.setAttribute("articleImageRepo", articleImageRepo);
		String imageFileName = null;
		try {
			imageFileName = FileUploadUtils.upload_file(request, "imageFileName");
		} catch (IOException | ServletException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		MemberDO member = (MemberDO) request.getAttribute("member");
		ArticleDO article = new ArticleDO();
		article.setTitle(request.getParameter("title"));
		article.setContent(request.getParameter("content"));
		article.setImageFileName(imageFileName);
		article.setParentNO(0);
		article.setId(member.getId());
		
		try {
			int articleNO = boardService.insertArticle(article);
			
			if (articleNO != 0 && imageFileName != null) {
				File srcFile = new File(articleImageRepo + File.separator + "temp"+ File.separator + imageFileName);
				
				File destDir = new File(articleImageRepo + File.separator + articleNO);
				destDir.mkdirs();
				FileUtils.moveFileToDirectory(srcFile, destDir, true);
			}
			
//				viewName = String.format("redirect:%s/board/listArticles", request.getContextPath());
			
			request.setAttribute("alertMessage", "새 게시글을 추가하였습니다.");
			request.setAttribute("redirectionUrl", request.getContextPath()+ "/board/listArticles");
			viewName = "alertAndRedirect";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return viewName;
	}

}
