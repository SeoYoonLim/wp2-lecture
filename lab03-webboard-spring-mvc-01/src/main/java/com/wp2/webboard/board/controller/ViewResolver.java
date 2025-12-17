package com.wp2.webboard.board.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ViewResolver {
	
	@Value("${view.prefix}")
	private String prefix;
	@Value("${view.suffix}")
	private String suffix;
	
	public String resolve(String viewName) {
		return prefix + viewName + suffix;
	}

}
