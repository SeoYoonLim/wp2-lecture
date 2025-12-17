package com.wp2.webboard.member.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.wp2.webboard.member.service.MemberDO;
import com.wp2.webboard.member.service.MemberService;
import com.wp2.webboard.member.service.MemberServiceImpl;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class MemberController
 */
@WebServlet("/member/*")
public class MemberController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MemberController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// step #1. get request parameters
		request.setCharacterEncoding("UTF-8");
		
		MemberService service = new MemberServiceImpl();
		
		// step #2. data processing
		String action = request.getPathInfo();
		System.out.println("action: " + action);
		
		String viewName = null;
		
		if ("/list".equals(action)) {
			try {
				List<MemberDO> memberList = service.listMember();
				
				request.setAttribute("memberList", memberList);
				viewName = "member/listMembers.jsp";
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
		}
		else if ("/join".equals(action)) {
			viewName="member/joinForm.jsp";
		}
		else if ("/insert".equals(action)) {
			MemberDO member = new MemberDO();
			member.setId(request.getParameter("id"));
			member.setPwd(request.getParameter("pwd"));
			member.setName(request.getParameter("name"));
			member.setEmail(request.getParameter("email"));
			
			try {
				service.insertMember(member);
				
				viewName=String.format("redirect:%s/member/list", request.getContextPath());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		else if ("/update_form".equals(action)) {
			MemberDO member = new MemberDO();
			member.setId(request.getParameter("id"));
			
			try {
				member = service.getMember(member);
				
				request.setAttribute("member", member);				
				viewName="member/updateForm.jsp";
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		else if ("/update".equals(action)) {
			MemberDO member = new MemberDO();
			member.setId(request.getParameter("id"));
			member.setPwd(request.getParameter("pwd"));
			member.setName(request.getParameter("name"));
			member.setEmail(request.getParameter("email"));
			
			try {
				service.updateMember(member);
				
				viewName=String.format("redirect:%s/member/list", request.getContextPath());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		else if ("/delete".equals(action)) {
			MemberDO member = new MemberDO();
			member.setId(request.getParameter("id"));
			
			try {
				service.deleteMember(member);
				
				viewName=String.format("redirect:%s/member/list", request.getContextPath());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		else if ("/login".equals(action)) {
			String method = request.getMethod();
			
			if (method.equalsIgnoreCase("GET")) {
				viewName = "member/loginForm.jsp";
			}
			else if (method.equalsIgnoreCase("POST")) {
				String id = request.getParameter("id");
				String pwd = request.getParameter("pwd");

				MemberDO member = new MemberDO();
				member.setId(id);
				
				try {
					member = service.getMember(member);
					
					if (member != null && pwd.equals(member.getPwd())) {
						HttpSession session = request.getSession();
						session.setAttribute("member", member);
						
						viewName=String.format("redirect:%s/board/listArticles", request.getContextPath());
					}
					else {
						response.setContentType("text/html;charset=utf-8");
						PrintWriter out = response.getWriter();
						out.print("<script>" + " alert('사용자 아이디 또는 비밀번호가 맞지 않습니다.');"
									+ " history.get(-1);" + "</script>");						
					}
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
