package com.wp2.todo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wp2.todo.dao.TodoDAO;
import com.wp2.todo.model.Todo;

@Service
@Transactional
public class TodoServiceImpl implements TodoService {
    
    @Autowired
    private TodoDAO todoDAO;
    
    @Override
    @Transactional(readOnly = true)
    public List<Todo> getAllTodos() {
        return todoDAO.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Todo getTodoById(int id) {
        return todoDAO.findById(id);
    }
    
    @Override
    public Todo createTodo(String item, String description) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("할 일 제목은 비어있을 수 없습니다.");
        }
        
        Todo todo = new Todo(item.trim(), description != null ? description.trim() : "", false);
        int affectedRows = todoDAO.save(todo);
        
        if (affectedRows > 0) {
            // 생성된 할 일을 ID로 조회하여 반환
            List<Todo> todos = todoDAO.findAll();
            return todos.stream()
                    .filter(t -> t.getItem().equals(item.trim()) && !t.isStatus())
                    .findFirst()
                    .orElse(null);
        }
        
        return null;
    }
    
    @Override
    public Todo updateTodo(int id, String item, String description, boolean status) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("할 일 제목은 비어있을 수 없습니다.");
        }
        
        Todo existingTodo = todoDAO.findById(id);
        if (existingTodo == null) {
            return null;
        }
        
        existingTodo.setItem(item.trim());
        existingTodo.setDescription(description != null ? description.trim() : "");
        existingTodo.setStatus(status);
        
        int affectedRows = todoDAO.update(existingTodo);
        return affectedRows > 0 ? existingTodo : null;
    }
    
    @Override
    public boolean deleteTodo(int id) {
        Todo existingTodo = todoDAO.findById(id);
        if (existingTodo == null) {
            return false;
        }
        
        int affectedRows = todoDAO.deleteById(id);
        return affectedRows > 0;
    }
    
    @Override
    public Todo toggleTodoStatus(int id) {
        Todo existingTodo = todoDAO.findById(id);
        if (existingTodo == null) {
            return null;
        }
        
        int affectedRows = todoDAO.toggleStatus(id);
        if (affectedRows > 0) {
            return todoDAO.findById(id);
        }
        
        return null;
    }
}
