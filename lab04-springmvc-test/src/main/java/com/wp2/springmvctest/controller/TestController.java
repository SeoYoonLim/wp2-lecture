package com.wp2.springmvctest.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TestController {
	
	@RequestMapping("/hello")
//	public ModelAndView hello() {
////		ModelAndView mv = new ModelAndView();
////		mv.setViewName("helloView");
//		ModelAndView mv = new ModelAndView("helloView");
//
//		mv.addObject("message", "Hi, Everyone!");
//		
//		return mv;		
//	}
	public String hello(Model model) {
		model.addAttribute("message", "Hi, Everyone!");
		
		return "helloView";		
	}	

//	@RequestMapping(value = "/bye", method=RequestMethod.GET)
	@GetMapping("/bye")
//	public ModelAndView bye() {
//		ModelAndView mv = new ModelAndView();
//		
//		mv.setViewName("byeView");
//		mv.addObject("message1", "This is Spring MVC test application.");
//		mv.addObject("message2", "Goodbye!");
//		
//		return mv;
//	}
//	public String bye(HttpServletRequest request, Model model) {
//		String target = request.getParameter("target");
//		if (target == null || target.isBlank())
//			target = "Everyone";
//				
//		model.addAttribute("message1", "This is Spring MVC test application.");
//		model.addAttribute("message2", target + ", Bye!!");
//		
//		return "byeView";
//	}
	public String bye(
		@RequestParam(name="target", defaultValue="Everyone") String target, 
		Model model) {
		model.addAttribute("message1", "This is Spring MVC test application.");
		model.addAttribute("message2", target + ", Bye!!");
		
		return "byeView";
	}

}
