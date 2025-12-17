package com.wp2.webboard.board.controller;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.wp2.webboard.board.service.ArticleDO;
import com.wp2.webboard.board.service.BoardService;
import com.wp2.webboard.board.service.BoardServiceImpl;
import com.wp2.webboard.member.service.MemberDO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

/**
 * Servlet implementation class BoardController
 */
//@WebServlet("/board/*")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024, 	// 메모리에 저장되는 임시 파일 크기(1MB)
    maxFileSize = 1024 * 1024 * 50,  	// 업로드 파일 최대 크기(50MB)
    maxRequestSize = 1024 * 1024 * 100 	// 요청 전체 크기(100MB)
)
public class BoardController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
//	public static final String ARTICLE_IMAGE_REPO = "D:\\board\\article_image";
	public static String ARTICLE_IMAGE_REPO;
	private int articlesPerPage;
	private int pagesPerSection;
	
	private ApplicationContext boardContext;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BoardController() {
        super();
        // TODO Auto-generated constructor stub
    }

    @Override
	public void init() throws ServletException {
		super.init();
		
		ARTICLE_IMAGE_REPO = getServletContext().getInitParameter("article_image_repo");
		articlesPerPage = Integer.parseInt(
			getServletContext().getInitParameter("articles_per_page"));
		pagesPerSection = Integer.parseInt(
			getServletContext().getInitParameter("pages_per_section"));
		
		boardContext = new ClassPathXmlApplicationContext(
				"com/wp2/webboard/config/BoardContextConfig.xml");
	}

	// HTTP 헤더에서 파일 이름 추출
    private String extractFileName(Part part) {
    	String fileName = null;
        String contentDisp = part.getHeader("content-disposition");
        for (String token : contentDisp.split(";")) {
            if (token.trim().startsWith("filename")) {
                fileName = token.substring(token.indexOf('=') + 1).trim().replace("\"", "");
                if (fileName.isBlank()) fileName = null;
                break;
            }
        }
        return fileName;
    }
    
    private String upload_file(HttpServletRequest request, String partName) throws IOException, ServletException
    {
    	File imageRepoDirPath = new File(ARTICLE_IMAGE_REPO);
    	if (!imageRepoDirPath.exists()) {
    		imageRepoDirPath.mkdir();
    	}
    	
        // 업로드된 파일 가져오기
        Part filePart = request.getPart(partName);
        String fileName = extractFileName(filePart);
        
        // 파일 저장
        if (fileName != null) {
	        try (InputStream inputStream = filePart.getInputStream()) {
	            File tempFile = new File(imageRepoDirPath + File.separator + "temp"+ File.separator + fileName);
	            try (FileOutputStream outputStream = new FileOutputStream(tempFile)) {
	                byte[] buffer = new byte[1024];
	                int bytesRead;
	                while ((bytesRead = inputStream.read(buffer)) != -1) {
	                    outputStream.write(buffer, 0, bytesRead);
	                }
	            }
	        }
        }
        
    	return fileName;
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// step #1. get request parameters
		request.setCharacterEncoding("UTF-8");

		boolean isLogged = false;
		MemberDO member = null;
		String action = null;
		String viewName = null;
		
		HttpSession session = request.getSession(false);
		if (session != null && (member = (MemberDO)session.getAttribute("member")) != null)
			isLogged = true;
		
		if (!isLogged) {
			request.setAttribute("alertMessage", "로그인이 하지 않았습니다. 먼저 로그인을 하세요.");
			request.setAttribute("redirectionUrl", request.getContextPath()+ "/member/login");
			viewName = "alertAndRedirect.jsp";
		}
		else {
			session.setAttribute("articlesPerPage", articlesPerPage);
			session.setAttribute("pagesPerSection", pagesPerSection);
							
//			BoardService service = new BoardServiceImpl();
			BoardService service = boardContext.getBean(
					com.wp2.webboard.board.service.BoardService.class);
			
			// step #2. data processing
			action = request.getPathInfo();
			System.out.println("action: " + action);
					
			if (action == null || "/listArticles".equals(action)) {
				String _section = request.getParameter("section");
				String _page = request.getParameter("page");
				
				int section = (_section != null && !_section.isBlank()) ? Integer.parseInt(_section) : 1;
				int page = (_page != null && !_page.isBlank()) ? Integer.parseInt(_page) : 1;
				
				try {
					Map<String, Object> articlePageMap = service.listArticles(section, page, articlesPerPage);
					System.out.println("Article Page Map: " + articlePageMap);
					
					request.setAttribute("articlePageMap", articlePageMap);
					viewName = "board/listArticles.jsp";
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			else if ("/articleForm".equals(action)) {
				viewName = "board/articleForm.jsp";
			}
			else if ("/addArticle".equals(action)) {
				String imageFileName = upload_file(request, "imageFileName");
				
				ArticleDO article = new ArticleDO();
				article.setTitle(request.getParameter("title"));
				article.setContent(request.getParameter("content"));
				article.setImageFileName(imageFileName);
				article.setParentNO(0);
				article.setId(member.getId());
				
				try {
					int articleNO = service.insertArticle(article);
					
					if (articleNO != 0 && imageFileName != null) {
						File srcFile = new File(ARTICLE_IMAGE_REPO + File.separator + "temp"+ File.separator + imageFileName);
						
						File destDir = new File(ARTICLE_IMAGE_REPO + File.separator + articleNO);
						destDir.mkdirs();
						FileUtils.moveFileToDirectory(srcFile, destDir, true);
					}
					
	//				viewName = String.format("redirect:%s/board/listArticles", request.getContextPath());
					
					request.setAttribute("alertMessage", "새 게시글을 추가하였습니다.");
					request.setAttribute("redirectionUrl", request.getContextPath()+ "/board/listArticles");
					viewName = "alertAndRedirect.jsp";
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			else if ("/viewArticle".equals(action)) {
				String strArticleNO = request.getParameter("articleNO");
				boolean isSuccessful = (strArticleNO != null) && !strArticleNO.isBlank();
				
				if (isSuccessful) {
					ArticleDO article = new ArticleDO();
					article.setArticleNO(Integer.parseInt(strArticleNO));
					
					try {
						article = service.getArticle(article);
						
						if (article != null) {
							request.setAttribute("article", article);
							viewName = String.format("board/viewArticle.jsp");						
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
					viewName = "alertAndRedirect.jsp";
				}
			}
			else if ("/modifyArticle".equals(action)) {
				String imageFileName = upload_file(request, "imageFileName");
				System.out.println(">>> imageFileName: " + imageFileName);
				
				int articleNO = Integer.parseInt(request.getParameter("articleNO"));
				String originalFileName = request.getParameter("originalFileName");
				
				ArticleDO article = new ArticleDO();
				article.setArticleNO(articleNO);
				article.setTitle(request.getParameter("title"));
				article.setContent(request.getParameter("content"));
				article.setImageFileName(imageFileName);
				
				try {
					service.updateArticle(article);
					
					if (imageFileName != null && imageFileName.length() > 0 
							&& !imageFileName.equals(originalFileName)) {
						File srcFile = new File(ARTICLE_IMAGE_REPO + File.separator + "temp"+ File.separator + imageFileName);
						
						File destDir = new File(ARTICLE_IMAGE_REPO + File.separator + articleNO);
						destDir.mkdirs();
						FileUtils.moveFileToDirectory(srcFile, destDir, true);
						
						File oldFile = new File(ARTICLE_IMAGE_REPO + File.separator + articleNO + File.separator + originalFileName);
						oldFile.delete();
					}
									
					request.setAttribute("alertMessage", "게시글을 수정하였습니다.");
					request.setAttribute("redirectionUrl", request.getContextPath()+ "/board/viewArticle?articleNO=" + articleNO);
					viewName = "alertAndRedirect.jsp";
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			else if ("/removeArticle".equals(action)) {
				int articleNO = Integer.parseInt(request.getParameter("articleNO"));
				
				ArticleDO article = new ArticleDO();
				article.setArticleNO(articleNO);
				
				try {
					// remove article data from DB
					List<Integer> articleList = service.removeArticle(article);
					
					// remove attached files from repository
					if (articleList != null && articleList.size() > 0) {
						for (int _articleNO : articleList) {
							File imgDir = new File(ARTICLE_IMAGE_REPO + File.separator + _articleNO);
							if (imgDir.exists()) {
								FileUtils.deleteDirectory(imgDir);
							}						
						}
					}
	
					// send response data
					request.setAttribute("alertMessage", "게시글을 삭제하였습니다.");
					request.setAttribute("redirectionUrl", request.getContextPath()+ "/board/listArticles");
					viewName = "alertAndRedirect.jsp";
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			else if ("/replyForm".equals(action)) {
				request.setAttribute("parentNO", request.getParameter("parentNO"));
				viewName = "board/replyForm.jsp";
			}
			else if ("/addReply".equals(action)) {
				String imageFileName = upload_file(request, "imageFileName");
				int parentID = Integer.parseInt(request.getParameter("parentNO"));
				
				ArticleDO article = new ArticleDO();
				article.setTitle(request.getParameter("title"));
				article.setContent(request.getParameter("content"));
				article.setImageFileName(imageFileName);
				article.setParentNO(parentID);
				article.setId(member.getId());
				
				try {
					// add reply data to DB
					int articleNO = service.addReply(article);
					
					// create image folder and move image file for reply article
					if (articleNO != 0 && imageFileName != null) {
						File srcFile = new File(ARTICLE_IMAGE_REPO + File.separator + "temp"+ File.separator + imageFileName);
						
						File destDir = new File(ARTICLE_IMAGE_REPO + File.separator + articleNO);
						destDir.mkdirs();
						FileUtils.moveFileToDirectory(srcFile, destDir, true);
					}
	
					// send response data
					request.setAttribute("alertMessage", "답글을 추가하였습니다.");
					request.setAttribute("redirectionUrl", request.getContextPath()+ "/board/listArticles");
					viewName = "alertAndRedirect.jsp";
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		
		// step #3. output processing results
		if (viewName != null) {
			if (viewName.startsWith("redirect:")) {
				int start = viewName.indexOf(":")+1;
				response.sendRedirect(viewName.substring(start));
			}
			else {
				viewName = "/WEB-INF/views/" + viewName;
				
				RequestDispatcher view = request.getRequestDispatcher(viewName);
				view.forward(request, response);
			}
		}
		else {
			response.setContentType("text/html;charset=UTF-8");
			
			PrintWriter out = response.getWriter();
			out.println("지원하지 않는 Action: " + action);
		}		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
