# 성적처리 웹 어플리케이션

웹프로그래밍 기말시험 프로젝트 - Spring Boot 기반 성적관리 시스템

## 프로젝트 개요

학생의 성적 정보를 웹에서 입력, 조회, 수정, 삭제하고, 총점/평균/등급을 자동 계산하는 성적처리 웹 어플리케이션입니다.

## 기술 스택

- **Language**: Java 21
- **Framework**: Spring Boot 4.0.0
- **Build Tool**: Maven
- **ORM**: Spring Data JPA
- **View**: Thymeleaf
- **Database**: H2 (Embedded)
- **Validation**: Spring Validation
- **Security**: Spring Security (Form Login, BCrypt, Session-based)

## 주요 기능

### 1. 학생 성적 관리 기능
- 학생, 교과목(코스), 성적 테이블 분리
- 성적 등록: 학생/교과목을 식별하여 성적 등록 (국어, 영어, 수학 3과목 지원)
- 성적 조회: 전체 학생 성적 목록 조회, 개별 학생 성적 상세 조회
- 성적 수정: 점수 수정 가능, 자동으로 총점/평균/등급 재계산
- 성적 삭제: 선택 학생 성적 삭제

### 2. 성적 계산 로직
- 평균 기준으로 등급 산출
  - 90점 이상: A
  - 80점 이상: B
  - 70점 이상: C
  - 60점 이상: D
  - 60점 미만: F

### 3. 보안 기능
- Form Login 방식
- Session 기반 인증
- Password BCrypt 암호화
- 역할 기반 접근 제어
  - 관리자(ADMIN): 학생, 과목, 성적 CRUD
  - 학생(STUDENT): 본인 성적 조회

## 실행 방법

### 1. 프로젝트 빌드
```bash
mvn clean install
```

### 2. 애플리케이션 실행
```bash
mvn spring-boot:run
```

### 3. 접속
- URL: http://localhost:8080
- H2 Console: http://localhost:8080/h2-console
  - JDBC URL: jdbc:h2:mem:gradedb
  - Username: sa
  - Password: (비어있음)

## 테스트 계정

### 관리자
- 아이디: `admin`
- 비밀번호: `admin123`

### 학생
- 아이디: `student1`, `student2`, `student3`
- 비밀번호: `student123`

## 프로젝트 구조

```
final-test/
├── src/main/java/com/wp2/grademanagement/
│   ├── config/
│   │   ├── DataInitializer.java      # 테스트 데이터 초기화
│   │   └── SecurityConfig.java        # Spring Security 설정
│   ├── constant/
│   │   └── UserRole.java             # 사용자 역할 enum
│   ├── controller/
│   │   ├── AuthController.java       # 인증 컨트롤러
│   │   ├── GradeController.java      # 성적 관리 컨트롤러
│   │   ├── HomeController.java      # 홈 컨트롤러
│   │   └── StudentGradeController.java # 학생 성적 조회 컨트롤러
│   ├── dto/
│   │   ├── GradeDto.java            # 성적 DTO
│   │   └── StudentDto.java          # 학생 DTO
│   ├── entity/
│   │   ├── Course.java              # 과목 엔티티
│   │   ├── Grade.java               # 성적 엔티티
│   │   ├── Student.java             # 학생 엔티티
│   │   └── User.java                # 사용자 엔티티
│   ├── repository/
│   │   ├── CourseRepository.java    # 과목 Repository
│   │   ├── GradeRepository.java     # 성적 Repository
│   │   ├── StudentRepository.java   # 학생 Repository
│   │   └── UserRepository.java      # 사용자 Repository
│   ├── service/
│   │   ├── CourseService.java       # 과목 서비스
│   │   ├── CourseServiceImpl.java
│   │   ├── GradeService.java        # 성적 서비스
│   │   ├── GradeServiceImpl.java
│   │   ├── StudentService.java      # 학생 서비스
│   │   ├── StudentServiceImpl.java
│   │   └── UserDetailsServiceImpl.java # Spring Security UserDetailsService
│   └── util/
│       └── PasswordUtil.java        # 비밀번호 해시 생성 유틸리티
├── src/main/resources/
│   ├── application.properties       # 애플리케이션 설정
│   ├── data.sql                     # 테스트 데이터 (참고용)
│   └── templates/
│       ├── auth/
│       │   └── login.html           # 로그인 페이지
│       └── grades/
│           ├── list.html            # 성적 목록
│           ├── form.html            # 성적 등록/수정 폼
│           ├── detail.html         # 성적 상세 (관리자)
│           └── my-detail.html      # 내 성적 조회 (학생)
└── pom.xml                          # Maven 설정

```

## 데이터베이스 스키마

### users 테이블
- user_id (PK)
- username (UNIQUE)
- password (BCrypt 암호화)
- name
- email
- role (ADMIN/STUDENT)

### students 테이블
- student_id (PK)
- student_number (UNIQUE, 학번)
- name
- email
- user_id (FK -> users)

### courses 테이블
- course_id (PK)
- course_code (UNIQUE, KOR/ENG/MATH)
- course_name

### grades 테이블
- grade_id (PK)
- student_id (FK -> students)
- course_id (FK -> courses)
- score (0-100)
- UNIQUE(student_id, course_id)

## 평가 기준 준수 사항

### 1. 프로그램 모듈 설계 및 소스 구현 완성도 (50%)
✅ 계층형 아키텍처 (Controller-Service-Repository)
✅ Entity 클래스 설계 (Student, Course, Grade, User)
✅ Spring Data JPA 사용
✅ Spring Validation 적용
✅ 완전한 CRUD 구현

### 2. 프로그램 동작 여부 및 기능 완성도 (30%)
✅ 성적 등록/조회/수정/삭제 기능
✅ 총점/평균/등급 자동 계산
✅ 데이터베이스 연동 (H2 Embedded)
✅ 사용자별 접근 제어

### 3. 사용자 인터페이스(UI) 편의성 (10%)
✅ Bootstrap 5를 사용한 모던한 UI
✅ 반응형 디자인
✅ 직관적인 네비게이션
✅ 사용자 피드백 메시지

### 4. 구현 소스 이해 정도 (10%)
✅ Entity 클래스 설명서 작성 (별도 PDF 파일)

## 주의사항

- 애플리케이션 실행 시 `DataInitializer`가 자동으로 테스트 데이터를 생성합니다.
- H2 데이터베이스는 메모리 모드로 실행되므로 애플리케이션 종료 시 데이터가 삭제됩니다.
- 실제 BCrypt 비밀번호 해시는 `PasswordUtil` 클래스를 실행하여 생성할 수 있습니다.

## 개발자 정보

- 프로젝트명: 성적처리 웹 어플리케이션
- 과목: 웹프로그래밍 II
- 제출일: 2024

