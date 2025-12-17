package com.wp2.todo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.wp2.todo.model.Todo;
import com.wp2.todo.service.TodoService;

@Controller
@RequestMapping("/todo")
public class TodoController {
    
    @Autowired
    private TodoService todoService;
    
    /**
     * 모든 할 일 항목 표시
     */
    @GetMapping("/list")
    public String listTodos(Model model) {
        List<Todo> todos = todoService.getAllTodos();
        model.addAttribute("todos", todos);
        return "todo/list";
    }
    
    /**
     * 새로운 할 일 생성 폼 표시
     */
    @GetMapping("/create")
    public String createTodoForm(Model model) {
        model.addAttribute("todo", new Todo());
        return "todo/create";
    }
    
    /**
     * 새로운 할 일 생성 처리
     */
    @PostMapping("/create")
    public String createTodo(@RequestParam("item") String item,
                            @RequestParam("description") String description,
                            RedirectAttributes redirectAttributes) {
        try {
            Todo createdTodo = todoService.createTodo(item, description);
            if (createdTodo != null) {
                redirectAttributes.addFlashAttribute("successMessage", "할 일이 성공적으로 생성되었습니다!");
            } else {
                redirectAttributes.addFlashAttribute("errorMessage", "할 일 생성에 실패했습니다.");
            }
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        
        return "redirect:/todo/list";
    }
    
    /**
     * 할 일 수정 폼 표시
     */
    @GetMapping("/edit")
    public String editTodoForm(@RequestParam("id") int id, Model model) {
        Todo todo = todoService.getTodoById(id);
        if (todo == null) {
            return "redirect:/todo/list";
        }
        model.addAttribute("todo", todo);
        return "todo/edit";
    }
    
    /**
     * 할 일 수정 처리
     */
    @PostMapping("/edit")
    public String updateTodo(@RequestParam("id") int id,
                           @RequestParam("item") String item,
                           @RequestParam("description") String description,
                           @RequestParam(value = "status", defaultValue = "false") boolean status,
                           RedirectAttributes redirectAttributes) {
        try {
            Todo updatedTodo = todoService.updateTodo(id, item, description, status);
            if (updatedTodo != null) {
                redirectAttributes.addFlashAttribute("successMessage", "할 일이 성공적으로 수정되었습니다!");
            } else {
                redirectAttributes.addFlashAttribute("errorMessage", "할 일을 찾을 수 없거나 수정에 실패했습니다.");
            }
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        
        return "redirect:/todo/list";
    }
    
    /**
     * 할 일 삭제
     */
    @PostMapping("/delete")
    public String deleteTodo(@RequestParam("id") int id, RedirectAttributes redirectAttributes) {
        boolean deleted = todoService.deleteTodo(id);
        if (deleted) {
            redirectAttributes.addFlashAttribute("successMessage", "할 일이 성공적으로 삭제되었습니다!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "할 일을 찾을 수 없거나 삭제에 실패했습니다.");
        }
        
        return "redirect:/todo/list";
    }
    
    /**
     * 할 일 상태 토글
     */
    @PostMapping("/toggle")
    public String toggleTodoStatus(@RequestParam("id") int id, RedirectAttributes redirectAttributes) {
        Todo updatedTodo = todoService.toggleTodoStatus(id);
        if (updatedTodo != null) {
            String statusMessage = updatedTodo.isStatus() ? "완료로 표시" : "대기로 표시";
            redirectAttributes.addFlashAttribute("successMessage", "할 일이 " + statusMessage + "되었습니다!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "할 일을 찾을 수 없거나 상태 변경에 실패했습니다.");
        }
        
        return "redirect:/todo/list";
    }
    
    /**
     * 루트 todo 경로를 리스트로 리다이렉트
     */
    @GetMapping
    public String redirectToList() {
        return "redirect:/todo/list";
    }
}
