package com.wp2.webboard.todo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.wp2.webboard.todo.service.TodoDO;
import com.wp2.webboard.todo.service.TodoService;

@Controller
@RequestMapping("/todo")
public class TodoController {
    
    @Autowired
    private TodoService todoService;
    
    /**
     * Display all todo items
     */
    @GetMapping("/list")
    public String listTodos(Model model) {
        List<TodoDO> todos = todoService.getAllTodos();
        model.addAttribute("todos", todos);
        return "todo/list";
    }
    
    /**
     * Display the form to create a new todo
     */
    @GetMapping("/create")
    public String createTodoForm(Model model) {
        model.addAttribute("todo", new TodoDO());
        return "todo/create";
    }
    
    /**
     * Process the creation of a new todo
     */
    @PostMapping("/create")
    public String createTodo(@RequestParam("item") String item,
                            @RequestParam("description") String description,
                            RedirectAttributes redirectAttributes) {
        try {
            TodoDO createdTodo = todoService.createTodo(item, description);
            if (createdTodo != null) {
                redirectAttributes.addFlashAttribute("successMessage", "Todo item created successfully!");
            } else {
                redirectAttributes.addFlashAttribute("errorMessage", "Failed to create todo item.");
            }
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        
        return "redirect:/todo/list";
    }
    
    /**
     * Display the form to edit an existing todo
     */
    @GetMapping("/edit")
    public String editTodoForm(@RequestParam("id") int id, Model model) {
        TodoDO todo = todoService.getTodoById(id);
        if (todo == null) {
            return "redirect:/todo/list";
        }
        model.addAttribute("todo", todo);
        return "todo/edit";
    }
    
    /**
     * Process the update of an existing todo
     */
    @PostMapping("/edit")
    public String updateTodo(@RequestParam("id") int id,
                           @RequestParam("item") String item,
                           @RequestParam("description") String description,
                           @RequestParam(value = "status", defaultValue = "false") boolean status,
                           RedirectAttributes redirectAttributes) {
        try {
            TodoDO updatedTodo = todoService.updateTodo(id, item, description, status);
            if (updatedTodo != null) {
                redirectAttributes.addFlashAttribute("successMessage", "Todo item updated successfully!");
            } else {
                redirectAttributes.addFlashAttribute("errorMessage", "Todo item not found or update failed.");
            }
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        
        return "redirect:/todo/list";
    }
    
    /**
     * Delete a todo item
     */
    @PostMapping("/delete")
    public String deleteTodo(@RequestParam("id") int id, RedirectAttributes redirectAttributes) {
        boolean deleted = todoService.deleteTodo(id);
        if (deleted) {
            redirectAttributes.addFlashAttribute("successMessage", "Todo item deleted successfully!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Todo item not found or deletion failed.");
        }
        
        return "redirect:/todo/list";
    }
    
    /**
     * Toggle the status of a todo item
     */
    @PostMapping("/toggle")
    public String toggleTodoStatus(@RequestParam("id") int id, RedirectAttributes redirectAttributes) {
        TodoDO updatedTodo = todoService.toggleTodoStatus(id);
        if (updatedTodo != null) {
            String statusMessage = updatedTodo.isStatus() ? "marked as completed" : "marked as pending";
            redirectAttributes.addFlashAttribute("successMessage", "Todo item " + statusMessage + "!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Todo item not found or status update failed.");
        }
        
        return "redirect:/todo/list";
    }
    
    /**
     * Redirect root todo path to list
     */
    @GetMapping
    public String redirectToList() {
        return "redirect:/todo/list";
    }
}




