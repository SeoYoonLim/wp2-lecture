package com.wp2.webboard.todo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class TodoServiceImpl implements TodoService {
    
    @Autowired
    private TodoDAO todoDAO;
    
    @Override
    @Transactional(readOnly = true)
    public List<TodoDO> getAllTodos() {
        return todoDAO.getAllTodos();
    }
    
    @Override
    @Transactional(readOnly = true)
    public TodoDO getTodoById(int id) {
        return todoDAO.getTodoById(id);
    }
    
    @Override
    public TodoDO createTodo(String item, String description) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("Todo item cannot be empty");
        }
        
        TodoDO todo = new TodoDO(item.trim(), description != null ? description.trim() : "", false);
        int affectedRows = todoDAO.insertTodo(todo);
        
        if (affectedRows > 0) {
            // Get the created todo with generated ID
            List<TodoDO> todos = todoDAO.getAllTodos();
            return todos.stream()
                    .filter(t -> t.getItem().equals(item.trim()) && !t.isStatus())
                    .findFirst()
                    .orElse(null);
        }
        
        return null;
    }
    
    @Override
    public TodoDO updateTodo(int id, String item, String description, boolean status) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("Todo item cannot be empty");
        }
        
        TodoDO existingTodo = todoDAO.getTodoById(id);
        if (existingTodo == null) {
            return null;
        }
        
        existingTodo.setItem(item.trim());
        existingTodo.setDescription(description != null ? description.trim() : "");
        existingTodo.setStatus(status);
        
        int affectedRows = todoDAO.updateTodo(existingTodo);
        return affectedRows > 0 ? existingTodo : null;
    }
    
    @Override
    public boolean deleteTodo(int id) {
        TodoDO existingTodo = todoDAO.getTodoById(id);
        if (existingTodo == null) {
            return false;
        }
        
        int affectedRows = todoDAO.deleteTodo(id);
        return affectedRows > 0;
    }
    
    @Override
    public TodoDO toggleTodoStatus(int id) {
        TodoDO existingTodo = todoDAO.getTodoById(id);
        if (existingTodo == null) {
            return null;
        }
        
        int affectedRows = todoDAO.toggleTodoStatus(id);
        if (affectedRows > 0) {
            return todoDAO.getTodoById(id);
        }
        
        return null;
    }
}




