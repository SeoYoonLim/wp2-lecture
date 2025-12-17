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
@WebServlet("/board/*")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024, 	// 메모리에 저장되는 임시 파일 크기(1MB)
    maxFileSize = 1024 * 1024 * 50,  	// 업로드 파일 최대 크기(50MB)
    maxRequestSize = 1024 * 1024 * 100 	// 요청 전체 크기(100MB)
)
public class BoardController2 extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
//	public static final String ARTICLE_IMAGE_REPO = "D:\\board\\article_image";
	public static String ARTICLE_IMAGE_REPO;
	private int articlesPerPage;
	private int pagesPerSection;
	
	private ApplicationContext boardContext;
	private HandlerMapping handlerMapping;
	private ViewResolver viewResolver;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BoardController2() {
        super();
        // TODO Auto-generated constructor stub
    }

    @Override
	public void init() throws ServletException {
		super.init();
		
		boardContext = new ClassPathXmlApplicationContext(
				"com/wp2/webboard/config/BoardContextConfig.xml");
		
		handlerMapping = boardContext.getBean(com.wp2.webboard.board.controller.HandlerMapping.class);
		viewResolver = boardContext.getBean(com.wp2.webboard.board.controller.ViewResolver.class);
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
			// step #2. data processing
			action = request.getPathInfo().substring(1);
			
			Controller handler = handlerMapping.getHandler(action);
			viewName = handler.handleRequest(request, response);
		}
		
		// step #3. output processing results
		if (viewName != null) {
			if (viewName.startsWith("redirect:")) {
				int start = viewName.indexOf(":")+1;
				response.sendRedirect(viewName.substring(start));
			}
			else {
				viewName = viewResolver.resolve(viewName);
				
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
