package com.wp2.webboard.board.controller;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.wp2.webboard.board.service.ArticleDO;
import com.wp2.webboard.board.service.BoardService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class ModifyArticleController implements Controller {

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
		
		int articleNO = Integer.parseInt(request.getParameter("articleNO"));
		String originalFileName = request.getParameter("originalFileName");
		
		ArticleDO article = new ArticleDO();
		article.setArticleNO(articleNO);
		article.setTitle(request.getParameter("title"));
		article.setContent(request.getParameter("content"));
		article.setImageFileName(imageFileName);
		
		try {
			boardService.updateArticle(article);
			
			if (imageFileName != null && imageFileName.length() > 0 
					&& !imageFileName.equals(originalFileName)) {
				File srcFile = new File(articleImageRepo + File.separator + "temp"+ File.separator + imageFileName);
				
				File destDir = new File(articleImageRepo + File.separator + articleNO);
				destDir.mkdirs();
				FileUtils.moveFileToDirectory(srcFile, destDir, true);
				
				File oldFile = new File(articleImageRepo + File.separator + articleNO + File.separator + originalFileName);
				oldFile.delete();
			}
							
			request.setAttribute("alertMessage", "게시글을 수정하였습니다.");
			request.setAttribute("redirectionUrl", request.getContextPath()+ "/board/viewArticle?articleNO=" + articleNO);
			viewName = "alertAndRedirect";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return viewName;
	}

}
