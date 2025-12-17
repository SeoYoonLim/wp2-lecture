# 웹프로그래밍II 과제 #3 - Thymeleaf & MyBatis 적용 웹보드

## 프로젝트 개요
lab07-webboard-mybatis 프로젝트를 기반으로 다음 기능을 구현한 프로젝트입니다:
1. 회원관리 기능에 MyBatis 적용 (XML Mapper + Annotation Mapper)
2. 모든 JSP를 Thymeleaf 템플릿으로 변환

## 주요 구현 내용

### 1. MyBatis 적용
- **XML Mapper 방식**: `src/main/resources/mappers/member-mapper.xml`
- **Annotation Mapper 방식**: `src/main/java/com/wp2/webboard/member/mapper/MemberMapper.java`
- **DAO 구현**: `MemberDAOByMybatis.java`

### 2. Thymeleaf 변환
#### 회원 관리 페이지 (4개)
- loginForm.html - 로그인 폼
- joinForm.html - 회원 가입 폼
- listMembers.html - 회원 목록
- updateForm.html - 회원 정보 수정 폼

#### 게시판 관리 페이지 (4개)
- listArticles.html - 게시글 목록
- articleForm.html - 게시글 작성 폼
- viewArticle.html - 게시글 상세보기
- replyForm.html - 답글 작성 폼

#### 공통 페이지 (1개)
- alertAndRedirect.html - 알림 및 리다이렉트

## 기술 스택
- Java 21
- Spring Framework 6.2.11
- MyBatis 3.5.19
- Thymeleaf 3.1.2
- H2 Database 2.3.232
- Maven

## 프로젝트 구조
```
wp_project3/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/wp2/webboard/
│   │   │       ├── board/ (게시판 관련)
│   │   │       ├── member/ (회원 관련)
│   │   │       ├── aop/ (AOP)
│   │   │       ├── config/ (설정)
│   │   │       └── interceptor/ (인터셉터)
│   │   ├── resources/
│   │   │   ├── mappers/ (MyBatis XML Mapper)
│   │   │   └── mybatis-config.xml
│   │   └── webapp/
│   │       └── WEB-INF/
│   │           ├── views/ (Thymeleaf 템플릿)
│   │           └── config/ (Spring 설정)
├── pom.xml
├── README.md
└── 과제보고서.md (상세 문서)
```

## 실행 방법

### 1. 빌드
```bash
mvn clean package
```

### 2. 서버 실행
- Tomcat 10.1 이상 서버에 배포
- 또는 IDE에서 직접 실행

### 3. 접속
```
회원 관리: http://localhost:8080/webboard/member/list
게시판: http://localhost:8080/webboard/board/listArticles
```

## 주요 변경 사항

### pom.xml
- Thymeleaf 3.1.2 의존성 추가

### dispatcher-context-config.xml
- Thymeleaf ViewResolver 설정 추가
- MemberMapper 패키지 스캔 추가

### mybatis-config.xml
- member-mapper.xml 등록

## 상세 문서
프로젝트의 상세한 구현 내용과 Thymeleaf 개요는 `과제보고서.md` 파일을 참고하세요.

## 구현 기능
- ✅ 회원 목록 조회
- ✅ 회원 가입
- ✅ 회원 정보 수정
- ✅ 회원 삭제
- ✅ 회원 로그인
- ✅ 게시글 목록 조회 (페이징)
- ✅ 게시글 작성
- ✅ 게시글 상세보기
- ✅ 게시글 수정/삭제
- ✅ 답글 작성
- ✅ 파일 업로드/다운로드

## 학습 성과
1. Thymeleaf 템플릿 엔진의 개념과 사용법 이해
2. MyBatis XML Mapper와 Annotation Mapper 구현
3. JSP에서 Thymeleaf로의 전환 경험
4. Spring MVC와 Thymeleaf의 통합 방법 학습

