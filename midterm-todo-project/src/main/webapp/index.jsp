<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>간단한 Todo 웹 애플리케이션</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            max-width: 800px;
            margin: 0 auto;
            padding: 20px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }
        .container {
            background-color: white;
            padding: 50px;
            border-radius: 20px;
            box-shadow: 0 15px 35px rgba(0,0,0,0.2);
            text-align: center;
        }
        h1 {
            color: #333;
            margin-bottom: 20px;
            font-size: 3em;
            background: linear-gradient(45deg, #667eea, #764ba2);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
            background-clip: text;
        }
        .description {
            color: #666;
            margin-bottom: 40px;
            line-height: 1.8;
            font-size: 18px;
        }
        .features {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 20px;
            margin-bottom: 40px;
        }
        .feature {
            padding: 20px;
            background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
            border-radius: 12px;
            text-align: center;
        }
        .feature-icon {
            font-size: 2.5em;
            margin-bottom: 10px;
        }
        .feature-title {
            font-weight: bold;
            color: #333;
            margin-bottom: 8px;
        }
        .feature-desc {
            font-size: 14px;
            color: #666;
        }
        .btn {
            display: inline-block;
            padding: 20px 40px;
            margin: 10px;
            text-decoration: none;
            border-radius: 12px;
            font-size: 18px;
            font-weight: 600;
            transition: all 0.3s ease;
            background: linear-gradient(45deg, #667eea, #764ba2);
            color: white;
        }
        .btn:hover {
            transform: translateY(-3px);
            box-shadow: 0 10px 30px rgba(0,0,0,0.3);
        }
        .tech-stack {
            margin-top: 30px;
            padding: 20px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border-radius: 12px;
            color: white;
        }
        .tech-stack h3 {
            margin-bottom: 15px;
        }
        .tech-items {
            display: flex;
            justify-content: center;
            gap: 20px;
            flex-wrap: wrap;
        }
        .tech-item {
            background: rgba(255,255,255,0.2);
            padding: 8px 16px;
            border-radius: 20px;
            font-size: 14px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>📝 간단한 Todo 웹 애플리케이션</h1>
        
        <div class="description">
            <p><strong>Spring WebMVC</strong>와 <strong>Spring JDBC</strong> 프레임워크를 사용하여 구축된 할 일 관리 웹 애플리케이션입니다.</p>
            <p>계층형 아키텍처를 통해 깔끔하고 효율적인 코드 구조를 제공합니다.</p>
        </div>
        
        <div class="features">
            <div class="feature">
                <div class="feature-icon">✅</div>
                <div class="feature-title">CRUD 작업</div>
                <div class="feature-desc">생성, 읽기, 수정, 삭제</div>
            </div>
            <div class="feature">
                <div class="feature-icon">🎨</div>
                <div class="feature-title">모던 UI</div>
                <div class="feature-desc">깔끔하고 반응형 디자인</div>
            </div>
            <div class="feature">
                <div class="feature-icon">🏗️</div>
                <div class="feature-title">계층형 구조</div>
                <div class="feature-desc">서비스 및 저장소 계층</div>
            </div>
            <div class="feature">
                <div class="feature-icon">💾</div>
                <div class="feature-title">데이터베이스</div>
                <div class="feature-desc">H2 데이터베이스 저장</div>
            </div>
        </div>
        
        <a href="<c:url value='/todo/list'/>" class="btn">🚀 할 일 목록 보기</a>
        
        <div class="tech-stack">
            <h3>🛠️ 기술 스택</h3>
            <div class="tech-items">
                <div class="tech-item">Spring WebMVC</div>
                <div class="tech-item">Spring JDBC</div>
                <div class="tech-item">H2 Database</div>
                <div class="tech-item">JSP/JSTL</div>
                <div class="tech-item">Maven</div>
                <div class="tech-item">Java 21</div>
            </div>
        </div>
    </div>
</body>
</html>
