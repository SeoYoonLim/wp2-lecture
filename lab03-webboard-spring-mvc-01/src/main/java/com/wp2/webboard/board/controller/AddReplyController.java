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
public class AddReplyController implements Controller {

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
		int parentID = Integer.parseInt(request.getParameter("parentNO"));
		
		MemberDO member = (MemberDO) request.getAttribute("member");
		ArticleDO article = new ArticleDO();
		article.setTitle(request.getParameter("title"));
		article.setContent(request.getParameter("content"));
		article.setImageFileName(imageFileName);
		article.setParentNO(parentID);
		article.setId(member.getId());
		
		try {
			// add reply data to DB
			int articleNO = boardService.addReply(article);
			
			// create image folder and move image file for reply article
			if (articleNO != 0 && imageFileName != null) {
				File srcFile = new File(articleImageRepo + File.separator + "temp"+ File.separator + imageFileName);
				
				File destDir = new File(articleImageRepo + File.separator + articleNO);
				destDir.mkdirs();
				FileUtils.moveFileToDirectory(srcFile, destDir, true);
			}

			// send response data
			request.setAttribute("alertMessage", "답글을 추가하였습니다.");
			request.setAttribute("redirectionUrl", request.getContextPath()+ "/board/listArticles");
			viewName = "alertAndRedirect";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return viewName;
	}

}
