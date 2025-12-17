package com.wp2.webboard.todo.service;

import java.util.List;

public interface TodoService {
    
    /**
     * Get all todo items
     * @return List of all todo items
     */
    List<TodoDO> getAllTodos();
    
    /**
     * Get a todo item by ID
     * @param id The todo item ID
     * @return TodoDO object or null if not found
     */
    TodoDO getTodoById(int id);
    
    /**
     * Create a new todo item
     * @param item The todo item title
     * @param description The todo item description
     * @return The created TodoDO object
     */
    TodoDO createTodo(String item, String description);
    
    /**
     * Update an existing todo item
     * @param id The todo item ID
     * @param item The updated item title
     * @param description The updated description
     * @param status The updated status
     * @return The updated TodoDO object or null if not found
     */
    TodoDO updateTodo(int id, String item, String description, boolean status);
    
    /**
     * Delete a todo item
     * @param id The todo item ID to delete
     * @return true if deleted successfully, false otherwise
     */
    boolean deleteTodo(int id);
    
    /**
     * Toggle the completion status of a todo item
     * @param id The todo item ID
     * @return The updated TodoDO object or null if not found
     */
    TodoDO toggleTodoStatus(int id);
}




