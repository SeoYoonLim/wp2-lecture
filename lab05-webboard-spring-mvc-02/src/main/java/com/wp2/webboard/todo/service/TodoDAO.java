package com.wp2.webboard.todo.service;

import java.util.List;

public interface TodoDAO {
    
    /**
     * Retrieve all todo items
     * @return List of all todo items
     */
    List<TodoDO> getAllTodos();
    
    /**
     * Retrieve a todo item by ID
     * @param id The todo item ID
     * @return TodoDO object or null if not found
     */
    TodoDO getTodoById(int id);
    
    /**
     * Insert a new todo item
     * @param todo The todo item to insert
     * @return The number of affected rows
     */
    int insertTodo(TodoDO todo);
    
    /**
     * Update an existing todo item
     * @param todo The todo item to update
     * @return The number of affected rows
     */
    int updateTodo(TodoDO todo);
    
    /**
     * Delete a todo item by ID
     * @param id The todo item ID to delete
     * @return The number of affected rows
     */
    int deleteTodo(int id);
    
    /**
     * Toggle the status of a todo item
     * @param id The todo item ID
     * @return The number of affected rows
     */
    int toggleTodoStatus(int id);
}

