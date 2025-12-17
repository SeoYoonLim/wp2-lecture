package com.wp2.todo.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.wp2.todo.model.Todo;

@Repository
public class TodoDAOImpl implements TodoDAO {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    private final RowMapper<Todo> todoRowMapper = new RowMapper<Todo>() {
        @Override
        public Todo mapRow(ResultSet rs, int rowNum) throws SQLException {
            Todo todo = new Todo();
            todo.setId(rs.getInt("id"));
            todo.setItem(rs.getString("item"));
            todo.setDescription(rs.getString("description"));
            todo.setStatus(rs.getBoolean("status"));
            
            // 타임스탬프 변환 처리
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
    public List<Todo> findAll() {
        String sql = "SELECT id, item, description, status, created_at, updated_at FROM todo ORDER BY created_at DESC";
        return jdbcTemplate.query(sql, todoRowMapper);
    }
    
    @Override
    public Todo findById(int id) {
        String sql = "SELECT id, item, description, status, created_at, updated_at FROM todo WHERE id = ?";
        List<Todo> todos = jdbcTemplate.query(sql, todoRowMapper, id);
        return todos.isEmpty() ? null : todos.get(0);
    }
    
    @Override
    public int save(Todo todo) {
        String sql = "INSERT INTO todo (item, description, status) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql, todo.getItem(), todo.getDescription(), todo.isStatus());
    }
    
    @Override
    public int update(Todo todo) {
        String sql = "UPDATE todo SET item = ?, description = ?, status = ?, updated_at = CURRENT_TIMESTAMP WHERE id = ?";
        return jdbcTemplate.update(sql, todo.getItem(), todo.getDescription(), todo.isStatus(), todo.getId());
    }
    
    @Override
    public int deleteById(int id) {
        String sql = "DELETE FROM todo WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
    
    @Override
    public int toggleStatus(int id) {
        String sql = "UPDATE todo SET status = NOT status, updated_at = CURRENT_TIMESTAMP WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
