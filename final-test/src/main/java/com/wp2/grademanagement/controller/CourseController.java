package com.wp2.grademanagement.controller;

import com.wp2.grademanagement.entity.Course;
import com.wp2.grademanagement.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/courses")
public class CourseController {
	
	private static final Logger log = LoggerFactory.getLogger(CourseController.class);
	
	private final CourseService courseService;
	
	public CourseController(CourseService courseService) {
		this.courseService = courseService;
	}
	
	@GetMapping
	public String listCourses(Model model) {
		List<Course> courses = courseService.getAllCourses();
		model.addAttribute("courses", courses);
		return "courses/list";
	}
	
	@GetMapping("/create")
	public String createForm(Model model) {
		model.addAttribute("course", new Course());
		return "courses/form";
	}
	
	@PostMapping("/create")
	public String create(@ModelAttribute Course course, RedirectAttributes redirectAttributes) {
		try {
			courseService.createCourse(course);
			redirectAttributes.addFlashAttribute("successMessage", "과목이 등록되었습니다.");
		} catch (IllegalArgumentException e) {
			redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
			return "redirect:/courses/create";
		}
		return "redirect:/courses";
	}
	
	@GetMapping("/edit/{id}")
	public String editForm(@PathVariable Long id, Model model) {
		try {
			Course course = courseService.getCourseById(id);
			model.addAttribute("course", course);
			return "courses/form";
		} catch (IllegalArgumentException e) {
			return "redirect:/courses";
		}
	}
	
	@PostMapping("/edit/{id}")
	public String update(@PathVariable Long id, @ModelAttribute Course course, RedirectAttributes redirectAttributes) {
		try {
			courseService.updateCourse(id, course);
			redirectAttributes.addFlashAttribute("successMessage", "과목 정보가 수정되었습니다.");
		} catch (IllegalArgumentException e) {
			redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
			return "redirect:/courses/edit/" + id;
		}
		return "redirect:/courses";
	}
	
	@PostMapping("/delete/{id}")
	public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		try {
			courseService.deleteCourse(id);
			redirectAttributes.addFlashAttribute("successMessage", "과목이 삭제되었습니다.");
		} catch (IllegalArgumentException e) {
			redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
		}
		return "redirect:/courses";
	}
}

