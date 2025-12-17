package com.wp2.webboard.board.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface Controller {
	
	String handleRequest(HttpServletRequest request, HttpServletResponse response);

}
