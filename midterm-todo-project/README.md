# 간단한 Todo 웹 애플리케이션

**Spring WebMVC**와 **Spring JDBC** 프레임워크를 사용하여 구축된 할 일 관리 웹 애플리케이션입니다.

## 🎯 프로젝트 개요

이 프로젝트는 웹 프로그래밍 II 중간고사를 위해 개발된 간단한 Todo 웹 애플리케이션입니다. Spring WebMVC와 Spring JDBC를 사용하여 계층형 아키텍처로 구현되었습니다.

## ✨ 주요 기능

- ✅ **CRUD 작업**: 할 일 항목 생성, 읽기, 수정, 삭제
- 🎨 **모던 UI**: 깔끔하고 반응형 사용자 인터페이스
- 🏗️ **계층형 아키텍처**: 서비스 및 저장소 계층
- 💾 **데이터베이스 저장**: Spring JDBC를 사용한 H2 데이터베이스
- 🔄 **상태 토글**: 완료/대기 상태 간 빠른 전환
- 📊 **통계 정보**: 전체, 완료, 대기 중인 할 일 개수 표시

## 🏗️ 아키텍처

애플리케이션은 계층형 아키텍처 패턴을 따릅니다:

### 1. 컨트롤러 계층 (`TodoController`)
- HTTP 요청 및 응답 처리
- URL을 비즈니스 로직에 매핑
- 뷰 렌더링 관리

### 2. 서비스 계층 (`TodoService` & `TodoServiceImpl`)
- 비즈니스 로직 포함
- 트랜잭션 관리
- 데이터 검증

### 3. 저장소 계층 (`TodoDAO` & `TodoDAOImpl`)
- 데이터베이스 액세스 작업
- SQL 쿼리 실행
- 데이터 매핑

### 4. 도메인 객체 (`Todo`)
- 할 일 항목 데이터 구조 표현
- 포함 항목: id, item, description, status, timestamps

## 🗄️ 데이터베이스 스키마

```sql
CREATE TABLE IF NOT EXISTS todo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    item VARCHAR(100) NOT NULL,
    description VARCHAR(1500),
    status BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

## 📋 할 일 항목 구조

- **id**: `int` - 기본 키, 자동 증가
- **item**: `string` (최대 100자) - 할 일 제목
- **description**: `string` (최대 1500자) - 할 일 설명
- **status**: `boolean` - 완료 상태 (true = 완료, false = 대기)
- **created_at**: `timestamp` - 생성 타임스탬프
- **updated_at**: `timestamp` - 마지막 업데이트 타임스탬프

## 🛠️ 기술 스택

- **Java 21**
- **Spring WebMVC 6.2.11**
- **Spring JDBC 6.2.11**
- **Spring Transaction 6.2.11**
- **H2 Database 2.3.232**
- **JSTL 3.0.1**
- **Maven 3.6+**
- **Tomcat Server**

## 📋 사전 요구사항

- Java 21+
- Maven 3.6+
- H2 데이터베이스 서버
- Tomcat 서버

## 🚀 설치 및 실행 방법

### 1. 데이터베이스 설정
1. H2 데이터베이스 서버 시작
2. `todo_db`라는 이름의 데이터베이스 생성
3. `src/main/resources/todo-schema.sql`의 SQL 스크립트 실행

### 2. 프로젝트 빌드
```bash
# 프로젝트 디렉토리로 이동
cd midterm-todo-project

# 프로젝트 빌드
mvn clean package

# WAR 파일을 Tomcat에 배포
# target/midterm-todo-project-1.0.0.war 파일을 Tomcat webapps 디렉토리에 복사
```

### 3. 애플리케이션 접근
- 브라우저를 열고 다음 주소로 이동: `http://localhost:8080/midterm-todo-project-1.0.0/`
- 또는: `http://localhost:8080/midterm-todo-project-1.0.0/todo/list`

## 📖 사용법

### 주요 기능

1. **모든 할 일 보기**: `/todo/list`
   - 모든 할 일 항목 표시
   - 완료 상태 표시
   - 통계 정보 표시
   - 작업 버튼 제공

2. **할 일 생성**: `/todo/create`
   - 새로운 할 일 항목 추가 폼
   - 필수: 할 일 제목
   - 선택: 설명

3. **할 일 수정**: `/todo/edit?id={id}`
   - 기존 할 일 항목 수정
   - 제목, 설명, 상태 업데이트

4. **상태 토글**: 완료/대기 간 빠른 전환
5. **할 일 삭제**: 확인과 함께 할 일 항목 제거

### URL 매핑

- `GET /todo/list` - 모든 할 일 표시
- `GET /todo/create` - 생성 폼 표시
- `POST /todo/create` - 새 할 일 처리
- `GET /todo/edit` - 수정 폼 표시
- `POST /todo/edit` - 할 일 업데이트 처리
- `POST /todo/delete` - 할 일 삭제
- `POST /todo/toggle` - 완료 상태 토글

## 🔧 기술적 구현

### Spring 설정
- **TodoWebConfig**: 뷰 리졸버, 리소스 핸들러, 데이터소스 설정
- **Component Scan**: 자동 빈 검색 (`com.wp2.todo` 패키지)
- **JdbcTemplate**: 데이터베이스 작업
- **DataSource**: H2 데이터베이스 연결

### 오류 처리
- 서비스 계층의 입력 검증
- 사용자 친화적 오류 메시지
- 파괴적 작업에 대한 확인 대화상자

## 📊 평가 기준 준수

✅ **프로그램 모듈 설계 및 소스 코드 완성도 (50%)**
- 서비스 및 저장소 계층을 포함한 계층형 아키텍처
- 완전한 CRUD 구현
- 적절한 Spring WebMVC 및 Spring JDBC 사용
- 깔끔하고 유지보수 가능한 코드 구조

✅ **프로그램 동작 및 기능 완성도 (40%)**
- 모든 CRUD 작업 작동
- 데이터베이스 저장 구현
- 상태 토글 기능
- 입력 검증 및 오류 처리

✅ **사용자 인터페이스 편의성 (10%)**
- 깔끔하고 모던한 UI 디자인
- 반응형 레이아웃
- 직관적인 내비게이션
- 사용자 피드백 메시지
- 통계 정보 표시

## 📁 프로젝트 구조

```
midterm-todo-project/
├── src/main/java/com/wp2/todo/
│   ├── config/
│   │   └── TodoWebConfig.java          # Spring 설정
│   ├── controller/
│   │   └── TodoController.java         # Spring MVC 컨트롤러
│   ├── service/
│   │   ├── TodoService.java            # 서비스 인터페이스
│   │   └── TodoServiceImpl.java        # 서비스 구현체
│   ├── dao/
│   │   ├── TodoDAO.java                # 저장소 인터페이스
│   │   └── TodoDAOImpl.java            # 저장소 구현체
│   └── model/
│       └── Todo.java                   # 도메인 객체
├── src/main/webapp/WEB-INF/views/todo/
│   ├── list.jsp                        # 할 일 목록 뷰
│   ├── create.jsp                      # 할 일 생성 뷰
│   └── edit.jsp                        # 할 일 수정 뷰
├── src/main/webapp/
│   ├── index.jsp                       # 메인 페이지
│   └── WEB-INF/web.xml                 # 웹 설정
├── src/main/resources/
│   └── todo-schema.sql                 # 데이터베이스 스키마
└── pom.xml                             # Maven 설정
```

## 🎨 UI/UX 특징

- **그라데이션 배경**: 시각적으로 매력적인 디자인
- **카드 기반 레이아웃**: 각 할 일 항목을 카드로 표시
- **상태별 색상 구분**: 완료/대기 상태를 색상으로 구분
- **호버 효과**: 마우스 오버 시 애니메이션 효과
- **반응형 디자인**: 다양한 화면 크기에 대응
- **통계 대시보드**: 할 일 현황을 한눈에 파악

## 📝 샘플 데이터

애플리케이션에는 다음 샘플 할 일 항목이 포함되어 있습니다:
1. "Spring MVC 과제 완료" - 학습 작업
2. "중간고사 공부" - 학업 작업  
3. "발표 준비" - 업무 작업 (완료됨)
4. "데이터베이스 설계" - 기술 작업
5. "UI/UX 개선" - 디자인 작업

## 🔮 향후 개선 사항

- 사용자 인증 및 권한 부여
- 할 일의 카테고리 및 태그
- 마감일 및 알림 기능
- 검색 및 필터링
- 일괄 작업 (선택 삭제, 상태 변경)
- 내보내기/가져오기 기능
- REST API 제공
- 모바일 앱 연동

## 📞 문의사항

프로젝트에 대한 문의사항이나 개선 제안이 있으시면 언제든지 연락해주세요.

---

**개발자**: 웹 프로그래밍 II 학생  
**개발 기간**: 2025년 중간고사  
**프레임워크**: Spring WebMVC + Spring JDBC  
**데이터베이스**: H2 Database
