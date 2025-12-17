<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>할 일 목록 - 간단한 Todo 웹 애플리케이션</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            max-width: 900px;
            margin: 0 auto;
            padding: 20px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
        }
        .container {
            background-color: white;
            padding: 30px;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.2);
        }
        h1 {
            color: #333;
            text-align: center;
            margin-bottom: 30px;
            font-size: 2.5em;
            background: linear-gradient(45deg, #667eea, #764ba2);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
            background-clip: text;
        }
        .alert {
            padding: 15px;
            margin-bottom: 20px;
            border-radius: 8px;
            font-weight: 500;
        }
        .alert-success {
            background-color: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }
        .alert-error {
            background-color: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
        .btn {
            display: inline-block;
            padding: 12px 24px;
            margin: 5px;
            text-decoration: none;
            border-radius: 8px;
            border: none;
            cursor: pointer;
            font-size: 14px;
            font-weight: 600;
            transition: all 0.3s ease;
        }
        .btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(0,0,0,0.2);
        }
        .btn-primary {
            background: linear-gradient(45deg, #667eea, #764ba2);
            color: white;
        }
        .btn-success {
            background: linear-gradient(45deg, #56ab2f, #a8e6cf);
            color: white;
        }
        .btn-warning {
            background: linear-gradient(45deg, #f093fb, #f5576c);
            color: white;
        }
        .btn-danger {
            background: linear-gradient(45deg, #ff416c, #ff4b2b);
            color: white;
        }
        .btn-sm {
            padding: 8px 16px;
            font-size: 12px;
        }
        .todo-item {
            border: 1px solid #e0e0e0;
            margin: 15px 0;
            padding: 20px;
            border-radius: 12px;
            background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
            transition: all 0.3s ease;
        }
        .todo-item:hover {
            transform: translateY(-3px);
            box-shadow: 0 8px 25px rgba(0,0,0,0.15);
        }
        .todo-item.completed {
            background: linear-gradient(135deg, #a8e6cf 0%, #dcedc1 100%);
            border-color: #4caf50;
        }
        .todo-item.completed .todo-title {
            text-decoration: line-through;
            color: #6c757d;
        }
        .todo-title {
            font-weight: bold;
            font-size: 18px;
            margin-bottom: 8px;
            color: #333;
        }
        .todo-description {
            color: #666;
            margin-bottom: 12px;
            line-height: 1.5;
        }
        .todo-meta {
            font-size: 12px;
            color: #999;
            margin-bottom: 15px;
        }
        .todo-actions {
            display: flex;
            gap: 10px;
            flex-wrap: wrap;
        }
        .no-todos {
            text-align: center;
            color: #666;
            font-style: italic;
            padding: 60px;
            background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
            border-radius: 12px;
        }
        .create-btn {
            text-align: center;
            margin-bottom: 30px;
        }
        .stats {
            display: flex;
            justify-content: space-around;
            margin-bottom: 30px;
            padding: 20px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border-radius: 12px;
            color: white;
        }
        .stat-item {
            text-align: center;
        }
        .stat-number {
            font-size: 2em;
            font-weight: bold;
        }
        .stat-label {
            font-size: 0.9em;
            opacity: 0.9;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>📝 간단한 Todo 웹 애플리케이션</h1>
        
        <!-- 통계 -->
        <div class="stats">
            <div class="stat-item">
                <div class="stat-number">${todos.size()}</div>
                <div class="stat-label">전체 할 일</div>
            </div>
            <div class="stat-item">
                <div class="stat-number">${todos.stream().filter(t -> t.isStatus()).count()}</div>
                <div class="stat-label">완료된 할 일</div>
            </div>
            <div class="stat-item">
                <div class="stat-number">${todos.stream().filter(t -> !t.isStatus()).count()}</div>
                <div class="stat-label">대기 중인 할 일</div>
            </div>
        </div>
        
        <!-- 플래시 메시지 -->
        <c:if test="${not empty successMessage}">
            <div class="alert alert-success">
                ✅ ${successMessage}
            </div>
        </c:if>
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">
                ❌ ${errorMessage}
            </div>
        </c:if>
        
        <!-- 새 할 일 생성 버튼 -->
        <div class="create-btn">
            <a href="<c:url value='/todo/create'/>" class="btn btn-primary">➕ 새 할 일 만들기</a>
        </div>
        
        <!-- 할 일 목록 -->
        <c:choose>
            <c:when test="${not empty todos}">
                <c:forEach var="todo" items="${todos}">
                    <div class="todo-item ${todo.status ? 'completed' : ''}">
                        <div class="todo-title">${todo.item}</div>
                        <c:if test="${not empty todo.description}">
                            <div class="todo-description">${todo.description}</div>
                        </c:if>
                        <div class="todo-meta">
                            📅 ID: ${todo.id} | 생성: ${todo.createdAt.toString().substring(0, 19).replace('T', ' ')}
                        </div>
                        <div class="todo-actions">
                            <form method="post" action="<c:url value='/todo/toggle'/>" style="display: inline;">
                                <input type="hidden" name="id" value="${todo.id}">
                                <button type="submit" class="btn btn-sm ${todo.status ? 'btn-warning' : 'btn-success'}">
                                    ${todo.status ? '⏳ 대기로 변경' : '✅ 완료로 변경'}
                                </button>
                            </form>
                            <a href="<c:url value='/todo/edit?id=${todo.id}'/>" class="btn btn-sm btn-primary">✏️ 수정</a>
                            <form method="post" action="<c:url value='/todo/delete'/>" style="display: inline;" 
                                  onsubmit="return confirm('정말로 이 할 일을 삭제하시겠습니까?')">
                                <input type="hidden" name="id" value="${todo.id}">
                                <button type="submit" class="btn btn-sm btn-danger">🗑️ 삭제</button>
                            </form>
                        </div>
                    </div>
                </c:forEach>
            </c:when>
            <c:otherwise>
                <div class="no-todos">
                    <h3>📝 아직 할 일이 없습니다!</h3>
                    <p>위의 "새 할 일 만들기" 버튼을 클릭해서 시작해보세요.</p>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>
