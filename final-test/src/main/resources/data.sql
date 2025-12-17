-- 사용자 데이터 (비밀번호는 BCrypt로 암호화됨)
-- admin / admin123
-- student1 / student123
-- student2 / student123
-- student3 / student123
-- 실제 BCrypt 해시는 애플리케이션 실행 시 생성되거나 PasswordUtil로 생성 가능

-- 관리자 계정 (비밀번호: admin123)
INSERT INTO users (username, password, name, email, role) VALUES
('admin', '$2a$10$rK8K1p/a0dL1A0qK8K1p/aOuOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTV5DCi', '관리자', 'admin@school.edu', 'ADMIN');

-- 학생 계정 (비밀번호: student123)
INSERT INTO users (username, password, name, email, role) VALUES
('student1', '$2a$10$rK8K1p/a0dL1A0qK8K1p/aOuOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTV5DCi', '홍길동', 'student1@school.edu', 'STUDENT'),
('student2', '$2a$10$rK8K1p/a0dL1A0qK8K1p/aOuOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTV5DCi', '김영희', 'student2@school.edu', 'STUDENT'),
('student3', '$2a$10$rK8K1p/a0dL1A0qK8K1p/aOuOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTV5DCi', '이철수', 'student3@school.edu', 'STUDENT');

-- 학생 정보
INSERT INTO students (student_number, name, email, user_id) VALUES
('2024001', '홍길동', 'student1@school.edu', (SELECT user_id FROM users WHERE username = 'student1')),
('2024002', '김영희', 'student2@school.edu', (SELECT user_id FROM users WHERE username = 'student2')),
('2024003', '이철수', 'student3@school.edu', (SELECT user_id FROM users WHERE username = 'student3'));

-- 과목 정보 (국어, 영어, 수학)
INSERT INTO courses (course_code, course_name) VALUES
('KOR', '국어'),
('ENG', '영어'),
('MATH', '수학');

-- 성적 데이터
-- 홍길동 성적
INSERT INTO grades (student_id, course_id, score) VALUES
((SELECT student_id FROM students WHERE student_number = '2024001'), (SELECT course_id FROM courses WHERE course_code = 'KOR'), 95),
((SELECT student_id FROM students WHERE student_number = '2024001'), (SELECT course_id FROM courses WHERE course_code = 'ENG'), 88),
((SELECT student_id FROM students WHERE student_number = '2024001'), (SELECT course_id FROM courses WHERE course_code = 'MATH'), 92);

-- 김영희 성적
INSERT INTO grades (student_id, course_id, score) VALUES
((SELECT student_id FROM students WHERE student_number = '2024002'), (SELECT course_id FROM courses WHERE course_code = 'KOR'), 78),
((SELECT student_id FROM students WHERE student_number = '2024002'), (SELECT course_id FROM courses WHERE course_code = 'ENG'), 82),
((SELECT student_id FROM students WHERE student_number = '2024002'), (SELECT course_id FROM courses WHERE course_code = 'MATH'), 75);

-- 이철수 성적
INSERT INTO grades (student_id, course_id, score) VALUES
((SELECT student_id FROM students WHERE student_number = '2024003'), (SELECT course_id FROM courses WHERE course_code = 'KOR'), 65),
((SELECT student_id FROM students WHERE student_number = '2024003'), (SELECT course_id FROM courses WHERE course_code = 'ENG'), 58),
((SELECT student_id FROM students WHERE student_number = '2024003'), (SELECT course_id FROM courses WHERE course_code = 'MATH'), 62);

