package com.wp2.todo.dao;

import java.util.List;
import com.wp2.todo.model.Todo;

public interface TodoDAO {
    
    /**
     * 모든 할 일 항목 조회
     * @return 모든 할 일 항목 목록
     */
    List<Todo> findAll();
    
    /**
     * ID로 할 일 항목 조회
     * @param id 할 일 항목 ID
     * @return 할 일 항목 또는 null
     */
    Todo findById(int id);
    
    /**
     * 새로운 할 일 항목 저장
     * @param todo 저장할 할 일 항목
     * @return 영향받은 행 수
     */
    int save(Todo todo);
    
    /**
     * 할 일 항목 수정
     * @param todo 수정할 할 일 항목
     * @return 영향받은 행 수
     */
    int update(Todo todo);
    
    /**
     * 할 일 항목 삭제
     * @param id 삭제할 할 일 항목 ID
     * @return 영향받은 행 수
     */
    int deleteById(int id);
    
    /**
     * 할 일 항목 상태 토글
     * @param id 상태를 토글할 할 일 항목 ID
     * @return 영향받은 행 수
     */
    int toggleStatus(int id);
}
