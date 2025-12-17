<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>할 일 수정 - 간단한 Todo 웹 애플리케이션</title>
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
        input[type="checkbox"] {
            margin-right: 10px;
            transform: scale(1.3);
            cursor: pointer;
        }
        .checkbox-group {
            display: flex;
            align-items: center;
            margin-bottom: 25px;
            padding: 15px;
            background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
            border-radius: 10px;
        }
        .checkbox-group label {
            margin-bottom: 0;
            cursor: pointer;
            font-size: 16px;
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
        .todo-info {
            background: linear-gradient(135deg, #f8f9fa 0%, #e9ecef 100%);
            padding: 20px;
            border-radius: 10px;
            margin-bottom: 25px;
            font-size: 14px;
            color: #495057;
            border-left: 4px solid #667eea;
        }
        .todo-info strong {
            color: #333;
        }
        .not-found {
            text-align: center;
            color: #dc3545;
            padding: 40px;
        }
        .not-found h3 {
            margin-bottom: 15px;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="back-link">
            <a href="<c:url value='/todo/list'/>">← 할 일 목록으로 돌아가기</a>
        </div>
        
        <h1>✏️ 할 일 수정</h1>
        
        <c:if test="${todo != null}">
            <div class="todo-info">
                <strong>할 일 ID:</strong> ${todo.id}<br>
                <strong>생성일:</strong> ${todo.createdAt.toString().substring(0, 19).replace('T', ' ')}<br>
                <c:if test="${todo.updatedAt != null}">
                    <strong>마지막 수정일:</strong> ${todo.updatedAt.toString().substring(0, 19).replace('T', ' ')}
                </c:if>
            </div>
            
            <form method="post" action="<c:url value='/todo/edit'/>">
                <input type="hidden" name="id" value="${todo.id}">
                
                <div class="form-group">
                    <label for="item">할 일 제목 <span class="required">*</span></label>
                    <input type="text" id="item" name="item" required maxlength="100" 
                           value="${todo.item}">
                    <div class="form-help">할 일의 제목을 입력하세요. (최대 100자)</div>
                </div>
                
                <div class="form-group">
                    <label for="description">상세 설명</label>
                    <textarea id="description" name="description" maxlength="1500">${todo.description}</textarea>
                    <div class="form-help">선택사항입니다. 할 일에 대한 자세한 내용을 입력하세요. (최대 1500자)</div>
                </div>
                
                <div class="checkbox-group">
                    <input type="checkbox" id="status" name="status" value="true" ${todo.status ? 'checked' : ''}>
                    <label for="status">완료로 표시</label>
                </div>
                
                <div class="btn-group">
                    <button type="submit" class="btn btn-primary">💾 수정 완료</button>
                    <a href="<c:url value='/todo/list'/>" class="btn btn-secondary">취소</a>
                </div>
            </form>
        </c:if>
        
        <c:if test="${todo == null}">
            <div class="not-found">
                <h3>❌ 할 일을 찾을 수 없습니다!</h3>
                <p>요청하신 할 일 항목을 찾을 수 없습니다.</p>
                <a href="<c:url value='/todo/list'/>" class="btn btn-secondary">할 일 목록으로 돌아가기</a>
            </div>
        </c:if>
    </div>
</body>
</html>
