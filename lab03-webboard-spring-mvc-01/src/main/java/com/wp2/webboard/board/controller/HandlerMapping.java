package com.wp2.webboard.board.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class HandlerMapping {
	
	@Autowired
	@Qualifier("handlerMap")
	private Map<String, Controller> handlerMap;
	
	public Controller  getController(String path) {
		return handlerMap.get(path);
	}

}
