package com.wp2.webboard.todo.service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class TodoDAOImpl implements TodoDAO {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    private final RowMapper<TodoDO> todoRowMapper = new RowMapper<TodoDO>() {
        @Override
        public TodoDO mapRow(ResultSet rs, int rowNum) throws SQLException {
            TodoDO todo = new TodoDO();
            todo.setId(rs.getInt("id"));
            todo.setItem(rs.getString("item"));
            todo.setDescription(rs.getString("description"));
            todo.setStatus(rs.getBoolean("status"));
            
            // Handle timestamp conversion
            java.sql.Timestamp createdAt = rs.getTimestamp("created_at");
            if (createdAt != null) {
                todo.setCreatedAt(createdAt.toLocalDateTime());
            }
            
            java.sql.Timestamp updatedAt = rs.getTimestamp("updated_at");
            if (updatedAt != null) {
                todo.setUpdatedAt(updatedAt.toLocalDateTime());
            }
            
            return todo;
        }
    };
    
    @Override
    public List<TodoDO> getAllTodos() {
        String sql = "SELECT id, item, description, status, created_at, updated_at FROM todo ORDER BY created_at DESC";
        return jdbcTemplate.query(sql, todoRowMapper);
    }
    
    @Override
    public TodoDO getTodoById(int id) {
        String sql = "SELECT id, item, description, status, created_at, updated_at FROM todo WHERE id = ?";
        List<TodoDO> todos = jdbcTemplate.query(sql, todoRowMapper, id);
        return todos.isEmpty() ? null : todos.get(0);
    }
    
    @Override
    public int insertTodo(TodoDO todo) {
        String sql = "INSERT INTO todo (item, description, status) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql, todo.getItem(), todo.getDescription(), todo.isStatus());
    }
    
    @Override
    public int updateTodo(TodoDO todo) {
        String sql = "UPDATE todo SET item = ?, description = ?, status = ?, updated_at = CURRENT_TIMESTAMP WHERE id = ?";
        return jdbcTemplate.update(sql, todo.getItem(), todo.getDescription(), todo.isStatus(), todo.getId());
    }
    
    @Override
    public int deleteTodo(int id) {
        String sql = "DELETE FROM todo WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
    
    @Override
    public int toggleTodoStatus(int id) {
        String sql = "UPDATE todo SET status = NOT status, updated_at = CURRENT_TIMESTAMP WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}




