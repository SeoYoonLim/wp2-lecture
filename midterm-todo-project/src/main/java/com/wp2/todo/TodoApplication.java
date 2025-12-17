package com.wp2.todo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import com.wp2.todo.config.TodoWebConfig;
import com.wp2.todo.service.TodoService;

public class TodoApplication {
    
    public static void main(String[] args) {
        System.out.println("🚀 Todo 애플리케이션 시작...");
        
        try {
            // Spring 컨텍스트 로드
            AnnotationConfigApplicationContext context = 
                new AnnotationConfigApplicationContext(TodoWebConfig.class);
            
            // TodoService 빈 가져오기
            TodoService todoService = context.getBean(TodoService.class);
            
            // 샘플 데이터 확인
            System.out.println("📝 할 일 목록:");
            todoService.getAllTodos().forEach(todo -> {
                System.out.println("- " + todo.getItem() + " (" + 
                    (todo.isStatus() ? "완료" : "대기") + ")");
            });
            
            System.out.println("✅ 애플리케이션이 성공적으로 시작되었습니다!");
            System.out.println("🌐 웹 브라우저에서 http://localhost:8080 으로 접속하세요.");
            
            // 컨텍스트 유지
            context.registerShutdownHook();
            
        } catch (Exception e) {
            System.err.println("❌ 애플리케이션 시작 중 오류 발생: " + e.getMessage());
            e.printStackTrace();
        }
    }
}




