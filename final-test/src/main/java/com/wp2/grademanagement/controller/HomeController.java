package com.wp2.grademanagement.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
	
	@GetMapping("/")
	public String home(Authentication authentication) {
		if (authentication != null && authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"))) {
			return "redirect:/grades";
		} else if (authentication != null && authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_STUDENT"))) {
			return "redirect:/my-grades";
		}
		return "redirect:/login";
	}
}

