package com.wp2.grademanagement.controller;

import com.wp2.grademanagement.dto.GradeDto;
import com.wp2.grademanagement.dto.StudentDto;
import com.wp2.grademanagement.entity.Course;
import com.wp2.grademanagement.entity.Student;
import com.wp2.grademanagement.service.CourseService;
import com.wp2.grademanagement.service.GradeService;
import com.wp2.grademanagement.service.StudentService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

@Controller
@RequestMapping("/grades")
public class GradeController {
	
	private static final Logger log = LoggerFactory.getLogger(GradeController.class);
	
	private final GradeService gradeService;
	private final StudentService studentService;
	private final CourseService courseService;
	
	public GradeController(GradeService gradeService, 
	                      StudentService studentService,
	                      CourseService courseService) {
		this.gradeService = gradeService;
		this.studentService = studentService;
		this.courseService = courseService;
	}
	
	// 성적 목록 화면 (검색 및 페이지네이션 지원)
	@GetMapping
	public String listGrades(
			@RequestParam(required = false, defaultValue = "") String keyword,
			@RequestParam(required = false, defaultValue = "0") int page,
			@RequestParam(required = false, defaultValue = "10") int size,
			@RequestParam(required = false, defaultValue = "studentNumber") String sortBy,
			Model model) {
		
		// 페이지네이션 설정 (학번 기준 정렬)
		Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
		
		// 검색 및 페이지네이션 적용
		Page<StudentDto> studentPage = gradeService.getAllStudentsWithGrades(keyword, pageable);
		
		model.addAttribute("students", studentPage.getContent());
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", studentPage.getTotalPages());
		model.addAttribute("totalElements", studentPage.getTotalElements());
		model.addAttribute("keyword", keyword);
		model.addAttribute("sortBy", sortBy);
		model.addAttribute("size", size);
		
		return "grades/list";
	}
	
	// 성적 등록 폼
	@GetMapping("/create")
	public String createForm(@RequestParam(required = false) Long studentId, Model model) {
		GradeDto gradeDto = new GradeDto();
		// 학생 상세 페이지에서 온 경우 해당 학생 미리 선택
		if (studentId != null) {
			gradeDto.setStudentId(studentId);
		}
		model.addAttribute("gradeDto", gradeDto);
		model.addAttribute("students", studentService.getAllStudents());
		model.addAttribute("courses", courseService.getAllCourses());
		return "grades/form";
	}
	
	// 성적 등록 처리
	@PostMapping("/create")
	public String create(@Valid @ModelAttribute GradeDto gradeDto, 
	                     BindingResult bindingResult,
	                     Model model,
	                     RedirectAttributes redirectAttributes) {
		if (bindingResult.hasErrors()) {
			model.addAttribute("students", studentService.getAllStudents());
			model.addAttribute("courses", courseService.getAllCourses());
			return "grades/form";
		}
		
		try {
			gradeService.createGrade(gradeDto);
			redirectAttributes.addFlashAttribute("successMessage", "성적이 등록되었습니다.");
		} catch (IllegalArgumentException e) {
			model.addAttribute("errorMessage", e.getMessage());
			model.addAttribute("students", studentService.getAllStudents());
			model.addAttribute("courses", courseService.getAllCourses());
			return "grades/form";
		}
		
		return "redirect:/grades";
	}
	
	// 성적 수정 폼
	@GetMapping("/edit/{id}")
	public String editForm(@PathVariable Long id, Model model) {
		try {
			// Grade 정보를 가져와서 DTO로 변환
			com.wp2.grademanagement.entity.Grade grade = gradeService.getGradeById(id);
			
			GradeDto gradeDto = new GradeDto();
			gradeDto.setGradeId(grade.getId());
			gradeDto.setStudentId(grade.getStudent().getId());
			gradeDto.setCourseId(grade.getCourse().getId());
			gradeDto.setScore(grade.getScore());
			gradeDto.setStudentNumber(grade.getStudent().getStudentNumber());
			gradeDto.setStudentName(grade.getStudent().getName());
			gradeDto.setCourseCode(grade.getCourse().getCourseCode());
			gradeDto.setCourseName(grade.getCourse().getCourseName());
			
			model.addAttribute("gradeDto", gradeDto);
			model.addAttribute("students", studentService.getAllStudents());
			model.addAttribute("courses", courseService.getAllCourses());
			model.addAttribute("gradeId", id);
			return "grades/form";
		} catch (IllegalArgumentException e) {
			return "redirect:/grades";
		}
	}
	
	// 성적 수정 처리
	@PostMapping("/edit/{id}")
	public String update(@PathVariable Long id,
	                    @Valid @ModelAttribute GradeDto gradeDto,
	                    BindingResult bindingResult,
	                    Model model,
	                    RedirectAttributes redirectAttributes) {
		if (bindingResult.hasErrors()) {
			model.addAttribute("students", studentService.getAllStudents());
			model.addAttribute("courses", courseService.getAllCourses());
			model.addAttribute("gradeId", id);
			return "grades/form";
		}
		
		try {
			gradeService.updateGrade(id, gradeDto);
			redirectAttributes.addFlashAttribute("successMessage", "성적이 수정되었습니다.");
		} catch (IllegalArgumentException e) {
			model.addAttribute("errorMessage", e.getMessage());
			model.addAttribute("students", studentService.getAllStudents());
			model.addAttribute("courses", courseService.getAllCourses());
			model.addAttribute("gradeId", id);
			return "grades/form";
		}
		
		return "redirect:/grades";
	}
	
	// 성적 삭제
	@PostMapping("/delete/{id}")
	public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		try {
			gradeService.deleteGrade(id);
			redirectAttributes.addFlashAttribute("successMessage", "성적이 삭제되었습니다.");
		} catch (IllegalArgumentException e) {
			redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
		}
		return "redirect:/grades";
	}
	
	// 성적 상세 조회
	@GetMapping("/student/{studentId}")
	public String studentDetail(@PathVariable Long studentId, Model model) {
		StudentDto student = gradeService.getStudentGrades(studentId);
		model.addAttribute("student", student);
		return "grades/detail";
	}
}

