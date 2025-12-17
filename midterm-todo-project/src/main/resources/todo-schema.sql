-- Todo 테이블 생성 SQL
CREATE TABLE IF NOT EXISTS todo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    item VARCHAR(100) NOT NULL,
    description VARCHAR(1500),
    status BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 샘플 데이터 삽입
INSERT INTO todo (item, description, status) VALUES 
('Spring MVC 과제 완료', 'Spring WebMVC와 Spring JDBC를 사용한 간단한 할 일 웹 애플리케이션 구현', FALSE),
('중간고사 공부', 'Spring 프레임워크 개념과 웹 개발 패턴 복습', FALSE),
('발표 준비', '최종 프로젝트 발표 슬라이드 작성', TRUE),
('데이터베이스 설계', 'Todo 애플리케이션을 위한 데이터베이스 스키마 설계', FALSE),
('UI/UX 개선', '사용자 인터페이스 디자인 및 사용자 경험 개선', FALSE);
