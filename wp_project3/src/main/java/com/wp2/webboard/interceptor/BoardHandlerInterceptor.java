package com.wp2.webboard.interceptor;

import org.springframework.web.servlet.HandlerInterceptor;

import com.wp2.webboard.member.service.MemberDO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class BoardHandlerInterceptor implements HandlerInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		MemberDO member = null;
		
		// check member login
		HttpSession session = request.getSession(false);
		if (session != null && (member = (MemberDO)session.getAttribute("member")) != null) {
			request.setAttribute("member", member);
		}
		else {
			request.setAttribute("alertMessage", "로그인이 하지 않았습니다. 먼저 로그인을 하세요.");
			request.setAttribute("redirectionUrl", request.getContextPath()+ "/member/login");
			
			RequestDispatcher view = request.getRequestDispatcher("/WEB-INF/views/alertAndRedirect.jsp");
			view.forward(request, response);
			
			return false;
		}
				
//		return HandlerInterceptor.super.preHandle(request, response, handler);
		return true;
	}

}
