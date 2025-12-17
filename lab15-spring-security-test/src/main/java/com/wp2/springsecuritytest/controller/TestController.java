package com.wp2.springsecuritytest.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestController {

	@GetMapping(value = {"/", "/hello"})
	public String hello() {
		
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		
		System.out.println("======================================");
		System.out.println("Principal: " + authentication.getPrincipal());
		System.out.println("Authorities: " + authentication.getAuthorities());
		System.out.println("Credentials: " + authentication.getCredentials());
		System.out.println("Authenticated: " + authentication.isAuthenticated());
		System.out.println("======================================");
		
		return "hello";
	}
	
}
