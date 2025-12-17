package com.wp2.springsecuritytest.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

	@GetMapping("/login")
	public String loginView() {
		return "login";
	}
	
	@GetMapping(value = "/login", params = {"failure"})
	public String loginFailure(Model model) {
		model.addAttribute("failureMessage", "로그인에 실패하였습니다!");
		return "login";
	}
	
}
