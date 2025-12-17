# Entity 클래스 설명서

## 개요

이 문서는 성적처리 웹 어플리케이션의 Entity 클래스에 대한 상세 설명을 제공합니다. 
JPA(Java Persistence API)를 사용하여 데이터베이스 테이블과 매핑되는 엔티티 클래스들의 구조와 관계를 설명합니다.

---

## 1. User 엔티티

### 목적
시스템 사용자(관리자 및 학생)의 인증 정보를 저장하는 엔티티입니다.

### 클래스 위치
`com.wp2.grademanagement.entity.User`

### 주요 필드

| 필드명 | 타입 | 설명 | 제약조건 |
|--------|------|------|----------|
| id | Long | 사용자 고유 ID (PK) | @Id, @GeneratedValue |
| username | String | 로그인 아이디 | @Column(unique=true, nullable=false) |
| password | String | 비밀번호 (BCrypt 암호화) | @Column(nullable=false) |
| name | String | 사용자 이름 | @Column(nullable=false) |
| email | String | 이메일 주소 | @Column(unique=true) |
| role | UserRole | 사용자 역할 (ADMIN/STUDENT) | @Enumerated(EnumType.STRING) |
| student | Student | 학생 정보 (학생인 경우) | @OneToOne(mappedBy="user") |

### 관계
- **One-to-One**: Student 엔티티와 양방향 관계
  - 학생 사용자의 경우 Student 엔티티와 연결
  - 관리자는 Student와 연결되지 않음

### 데이터베이스 매핑
- 테이블명: `users`
- Primary Key: `user_id`
- Unique 제약: `username`, `email`

### 사용 예시
```java
User admin = new User();
admin.setUsername("admin");
admin.setPassword(passwordEncoder.encode("admin123"));
admin.setName("관리자");
admin.setEmail("admin@school.edu");
admin.setRole(UserRole.ADMIN);
```

---

## 2. Student 엔티티

### 목적
학생의 기본 정보를 저장하는 엔티티입니다.

### 클래스 위치
`com.wp2.grademanagement.entity.Student`

### 주요 필드

| 필드명 | 타입 | 설명 | 제약조건 |
|--------|------|------|----------|
| id | Long | 학생 고유 ID (PK) | @Id, @GeneratedValue |
| studentNumber | String | 학번 | @Column(unique=true, nullable=false) |
| name | String | 학생 이름 | @Column(nullable=false) |
| email | String | 이메일 주소 | @Column |
| user | User | 사용자 계정 정보 | @OneToOne, @JoinColumn |
| grades | List<Grade> | 성적 목록 | @OneToMany(mappedBy="student") |

### 관계
- **One-to-One**: User 엔티티와 양방향 관계
  - 각 학생은 하나의 User 계정과 연결
- **One-to-Many**: Grade 엔티티와 양방향 관계
  - 한 학생은 여러 개의 성적을 가질 수 있음
  - `cascade = {CascadeType.PERSIST, CascadeType.MERGE}` 설정으로 학생 저장/수정 시 성적도 함께 처리
  - 개별 성적 삭제는 명시적으로 처리 (cascade delete 방지)

### 데이터베이스 매핑
- 테이블명: `students`
- Primary Key: `student_id`
- Foreign Key: `user_id` -> `users.user_id`
- Unique 제약: `student_number`

### 사용 예시
```java
Student student = new Student();
student.setStudentNumber("2024001");
student.setName("홍길동");
student.setEmail("student1@school.edu");
student.setUser(user);
```

---

## 3. Course 엔티티

### 목적
교과목 정보를 저장하는 엔티티입니다. 현재는 국어, 영어, 수학 3과목만 지원합니다.

### 클래스 위치
`com.wp2.grademanagement.entity.Course`

### 주요 필드

| 필드명 | 타입 | 설명 | 제약조건 |
|--------|------|------|----------|
| id | Long | 과목 고유 ID (PK) | @Id, @GeneratedValue |
| courseCode | String | 과목 코드 (KOR/ENG/MATH) | @Column(unique=true, nullable=false) |
| courseName | String | 과목명 | @Column(nullable=false) |
| grades | List<Grade> | 성적 목록 | @OneToMany(mappedBy="course") |

### 관계
- **One-to-Many**: Grade 엔티티와 양방향 관계
  - 한 과목은 여러 학생의 성적을 가질 수 있음
  - `cascade = {CascadeType.PERSIST, CascadeType.MERGE}` 설정으로 과목 저장/수정 시 성적도 함께 처리
  - 개별 성적 삭제는 명시적으로 처리 (cascade delete 방지)

### 데이터베이스 매핑
- 테이블명: `courses`
- Primary Key: `course_id`
- Unique 제약: `course_code`

### 사용 예시
```java
Course kor = new Course();
kor.setCourseCode("KOR");
kor.setCourseName("국어");
```

---

## 4. Grade 엔티티

### 목적
학생의 과목별 성적 정보를 저장하는 엔티티입니다. 총점, 평균, 등급은 서비스 계층에서 계산됩니다.

### 클래스 위치
`com.wp2.grademanagement.entity.Grade`

### 주요 필드

| 필드명 | 타입 | 설명 | 제약조건 |
|--------|------|------|----------|
| id | Long | 성적 고유 ID (PK) | @Id, @GeneratedValue |
| student | Student | 학생 정보 | @ManyToOne, @JoinColumn |
| course | Course | 과목 정보 | @ManyToOne, @JoinColumn |
| score | Integer | 점수 (0-100) | @Column(nullable=false) |
| totalScore | Integer | 총점 (계산 필드) | @Transient |
| averageScore | Double | 평균 (계산 필드) | @Transient |
| gradeLetter | String | 등급 (A/B/C/D/F) | @Transient |

### 관계
- **Many-to-One**: Student 엔티티와 양방향 관계
  - 여러 성적이 하나의 학생에 속함
- **Many-to-One**: Course 엔티티와 양방향 관계
  - 여러 성적이 하나의 과목에 속함

### 데이터베이스 매핑
- 테이블명: `grades`
- Primary Key: `grade_id`
- Foreign Keys: 
  - `student_id` -> `students.student_id`
  - `course_id` -> `courses.course_id`
- Unique 제약: `(student_id, course_id)` - 한 학생은 한 과목에 대해 하나의 성적만 가질 수 있음

### 계산 필드
- `totalScore`, `averageScore`, `gradeLetter`는 `@Transient` 어노테이션으로 데이터베이스에 저장되지 않으며, 서비스 계층에서 계산됩니다.

### 사용 예시
```java
Grade grade = new Grade();
grade.setStudent(student);
grade.setCourse(course);
grade.setScore(95);
```

---

## 엔티티 관계도

```
User (1) <-----> (1) Student
                      |
                      | (1)
                      |
                      v
                   (N) Grade
                      |
                      | (N)
                      |
                      v
                   (1) Course
```

### 관계 설명
1. **User ↔ Student**: One-to-One
   - 한 사용자는 하나의 학생 정보를 가질 수 있음 (학생인 경우)
   - 한 학생은 하나의 사용자 계정을 가짐

2. **Student ↔ Grade**: One-to-Many
   - 한 학생은 여러 개의 성적을 가질 수 있음
   - 한 성적은 하나의 학생에 속함

3. **Course ↔ Grade**: One-to-Many
   - 한 과목은 여러 학생의 성적을 가질 수 있음
   - 한 성적은 하나의 과목에 속함

---

## JPA 어노테이션 설명

### @Entity
- 클래스를 JPA 엔티티로 선언
- 데이터베이스 테이블과 매핑됨

### @Table
- 엔티티와 매핑할 테이블명 지정
- 예: `@Table(name = "students")`

### @Id
- Primary Key 필드를 지정

### @GeneratedValue
- Primary Key 자동 생성 전략 지정
- `GenerationType.IDENTITY`: 데이터베이스의 AUTO_INCREMENT 사용

### @Column
- 컬럼 속성 지정
- `nullable`, `unique`, `length` 등 설정 가능

### @OneToOne
- 일대일 관계 매핑
- `mappedBy`: 양방향 관계에서 주인을 지정

### @OneToMany
- 일대다 관계 매핑
- `mappedBy`: 양방향 관계에서 주인을 지정
- `cascade`: 연관된 엔티티의 영속성 전이 설정
- `orphanRemoval`: 고아 객체 자동 삭제

### @ManyToOne
- 다대일 관계 매핑
- `@JoinColumn`: 외래 키 컬럼명 지정

### @Transient
- 데이터베이스에 저장하지 않는 필드
- 계산된 값이나 임시 데이터에 사용

### @Enumerated
- Enum 타입 매핑
- `EnumType.STRING`: Enum 이름을 문자열로 저장

---

## 데이터 무결성

### 제약조건
1. **Unique 제약**
   - `users.username`: 로그인 아이디 중복 불가
   - `users.email`: 이메일 중복 불가
   - `students.student_number`: 학번 중복 불가
   - `courses.course_code`: 과목 코드 중복 불가
   - `grades(student_id, course_id)`: 한 학생의 한 과목에 대한 성적은 하나만 존재

2. **Foreign Key 제약**
   - `students.user_id` -> `users.user_id`
   - `grades.student_id` -> `students.student_id`
   - `grades.course_id` -> `courses.course_id`

3. **Cascade 설정**
   - Student 저장/수정 시 관련 Grade도 함께 저장/수정 (PERSIST, MERGE)
   - Course 저장/수정 시 관련 Grade도 함께 저장/수정 (PERSIST, MERGE)
   - 개별 성적 삭제는 명시적으로 처리하여 데이터 무결성 보장

---

## 성능 최적화

### Lazy Loading
- `@ManyToOne(fetch = FetchType.LAZY)`: 지연 로딩 사용
- 필요한 시점에만 연관 엔티티를 로드하여 성능 향상

### Fetch Join
- Repository에서 `JOIN FETCH`를 사용하여 N+1 문제 해결
- 예: `StudentRepository.findAllWithGrades()`

---

## 결론

본 애플리케이션의 Entity 클래스들은 다음과 같은 특징을 가집니다:

1. **명확한 책임 분리**: User(인증), Student(학생 정보), Course(과목), Grade(성적)로 역할이 명확히 분리됨
2. **정규화된 설계**: 데이터 중복을 최소화하고 무결성을 보장
3. **유연한 확장성**: 새로운 과목이나 필드를 추가하기 용이한 구조
4. **안전한 관계 설정**: Cascade와 Foreign Key를 통한 데이터 무결성 보장

이러한 설계를 통해 안정적이고 확장 가능한 성적관리 시스템을 구현할 수 있습니다.


