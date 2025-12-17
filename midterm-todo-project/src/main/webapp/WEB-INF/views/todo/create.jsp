<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>새 할 일 만들기 - 간단한 Todo 웹 애플리케이션</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            max-width: 700px;
            margin: 0 auto;
            padding: 20px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
        }
        .container {
            background-color: white;
            padding: 40px;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.2);
        }
        h1 {
            color: #333;
            text-align: center;
            margin-bottom: 30px;
            font-size: 2.2em;
            background: linear-gradient(45deg, #667eea, #764ba2);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
            background-clip: text;
        }
        .form-group {
            margin-bottom: 25px;
        }
        label {
            display: block;
            margin-bottom: 8px;
            font-weight: 600;
            color: #333;
            font-size: 16px;
        }
        input[type="text"], textarea {
            width: 100%;
            padding: 15px;
            border: 2px solid #e0e0e0;
            border-radius: 10px;
            font-size: 16px;
            box-sizing: border-box;
            transition: border-color 0.3s ease;
        }
        input[type="text"]:focus, textarea:focus {
            outline: none;
            border-color: #667eea;
            box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
        }
        textarea {
            height: 120px;
            resize: vertical;
            font-family: inherit;
        }
        .btn {
            display: inline-block;
            padding: 15px 30px;
            margin: 10px;
            text-decoration: none;
            border-radius: 10px;
            border: none;
            cursor: pointer;
            font-size: 16px;
            font-weight: 600;
            transition: all 0.3s ease;
        }
        .btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 8px 25px rgba(0,0,0,0.2);
        }
        .btn-primary {
            background: linear-gradient(45deg, #667eea, #764ba2);
            color: white;
        }
        .btn-secondary {
            background: linear-gradient(45deg, #6c757d, #495057);
            color: white;
        }
        .btn-group {
            text-align: center;
            margin-top: 40px;
        }
        .required {
            color: #dc3545;
            font-weight: bold;
        }
        .form-help {
            font-size: 14px;
            color: #6c757d;
            margin-top: 5px;
        }
        .back-link {
            margin-bottom: 30px;
        }
        .back-link a {
            color: #667eea;
            text-decoration: none;
            font-weight: 500;
        }
        .back-link a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="back-link">
            <a href="<c:url value='/todo/list'/>">← 할 일 목록으로 돌아가기</a>
        </div>
        
        <h1>➕ 새 할 일 만들기</h1>
        
        <form method="post" action="<c:url value='/todo/create'/>">
            <div class="form-group">
                <label for="item">할 일 제목 <span class="required">*</span></label>
                <input type="text" id="item" name="item" required maxlength="100" 
                       placeholder="예: Spring MVC 과제 완료" value="${param.item}">
                <div class="form-help">할 일의 제목을 입력하세요. (최대 100자)</div>
            </div>
            
            <div class="form-group">
                <label for="description">상세 설명</label>
                <textarea id="description" name="description" maxlength="1500" 
                          placeholder="할 일에 대한 자세한 설명을 입력하세요...">${param.description}</textarea>
                <div class="form-help">선택사항입니다. 할 일에 대한 자세한 내용을 입력하세요. (최대 1500자)</div>
            </div>
            
            <div class="btn-group">
                <button type="submit" class="btn btn-primary">✨ 할 일 만들기</button>
                <a href="<c:url value='/todo/list'/>" class="btn btn-secondary">취소</a>
            </div>
        </form>
    </div>
</body>
</html>
