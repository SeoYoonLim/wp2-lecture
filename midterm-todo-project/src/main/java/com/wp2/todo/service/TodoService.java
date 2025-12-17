package com.wp2.todo.service;

import java.util.List;
import com.wp2.todo.model.Todo;

public interface TodoService {
    
    /**
     * 모든 할 일 항목 조회
     * @return 모든 할 일 항목 목록
     */
    List<Todo> getAllTodos();
    
    /**
     * ID로 할 일 항목 조회
     * @param id 할 일 항목 ID
     * @return 할 일 항목 또는 null
     */
    Todo getTodoById(int id);
    
    /**
     * 새로운 할 일 항목 생성
     * @param item 할 일 제목
     * @param description 할 일 설명
     * @return 생성된 할 일 항목
     */
    Todo createTodo(String item, String description);
    
    /**
     * 할 일 항목 수정
     * @param id 할 일 항목 ID
     * @param item 수정할 제목
     * @param description 수정할 설명
     * @param status 수정할 상태
     * @return 수정된 할 일 항목 또는 null
     */
    Todo updateTodo(int id, String item, String description, boolean status);
    
    /**
     * 할 일 항목 삭제
     * @param id 삭제할 할 일 항목 ID
     * @return 삭제 성공 여부
     */
    boolean deleteTodo(int id);
    
    /**
     * 할 일 항목 상태 토글
     * @param id 상태를 토글할 할 일 항목 ID
     * @return 토글된 할 일 항목 또는 null
     */
    Todo toggleTodoStatus(int id);
}
