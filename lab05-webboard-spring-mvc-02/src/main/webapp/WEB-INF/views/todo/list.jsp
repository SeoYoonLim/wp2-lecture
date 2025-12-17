<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Todo List - Simple Todo Web Application</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 800px;
            margin: 0 auto;
            padding: 20px;
            background-color: #f5f5f5;
        }
        .container {
            background-color: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        h1 {
            color: #333;
            text-align: center;
            margin-bottom: 30px;
        }
        .alert {
            padding: 15px;
            margin-bottom: 20px;
            border-radius: 5px;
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
            padding: 10px 20px;
            margin: 5px;
            text-decoration: none;
            border-radius: 5px;
            border: none;
            cursor: pointer;
            font-size: 14px;
        }
        .btn-primary {
            background-color: #007bff;
            color: white;
        }
        .btn-success {
            background-color: #28a745;
            color: white;
        }
        .btn-warning {
            background-color: #ffc107;
            color: #212529;
        }
        .btn-danger {
            background-color: #dc3545;
            color: white;
        }
        .btn-sm {
            padding: 5px 10px;
            font-size: 12px;
        }
        .todo-item {
            border: 1px solid #ddd;
            margin: 10px 0;
            padding: 15px;
            border-radius: 5px;
            background-color: #f9f9f9;
        }
        .todo-item.completed {
            background-color: #e8f5e8;
            border-color: #28a745;
        }
        .todo-item.completed .todo-title {
            text-decoration: line-through;
            color: #6c757d;
        }
        .todo-title {
            font-weight: bold;
            font-size: 16px;
            margin-bottom: 5px;
        }
        .todo-description {
            color: #666;
            margin-bottom: 10px;
        }
        .todo-meta {
            font-size: 12px;
            color: #999;
        }
        .todo-actions {
            margin-top: 10px;
        }
        .no-todos {
            text-align: center;
            color: #666;
            font-style: italic;
            padding: 40px;
        }
        .create-btn {
            text-align: center;
            margin-bottom: 30px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>📝 Simple Todo Web Application</h1>
        
        <!-- Flash Messages -->
        <c:if test="${not empty successMessage}">
            <div class="alert alert-success">
                ${successMessage}
            </div>
        </c:if>
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">
                ${errorMessage}
            </div>
        </c:if>
        
        <!-- Create New Todo Button -->
        <div class="create-btn">
            <a href="<c:url value='/todo/create'/>" class="btn btn-primary">➕ Create New Todo</a>
        </div>
        
        <!-- Todo List -->
        <c:choose>
            <c:when test="${not empty todos}">
                <c:forEach var="todo" items="${todos}">
                    <div class="todo-item ${todo.status ? 'completed' : ''}">
                        <div class="todo-title">${todo.item}</div>
                        <c:if test="${not empty todo.description}">
                            <div class="todo-description">${todo.description}</div>
                        </c:if>
                        <div class="todo-meta">
                            Created: <fmt:formatDate value="${todo.createdAt}" pattern="yyyy-MM-dd HH:mm"/>
                            <c:if test="${todo.updatedAt != null}">
                                | Updated: <fmt:formatDate value="${todo.updatedAt}" pattern="yyyy-MM-dd HH:mm"/>
                            </c:if>
                        </div>
                        <div class="todo-actions">
                            <form method="post" action="<c:url value='/todo/toggle'/>" style="display: inline;">
                                <input type="hidden" name="id" value="${todo.id}">
                                <button type="submit" class="btn btn-sm ${todo.status ? 'btn-warning' : 'btn-success'}">
                                    ${todo.status ? '⏳ Mark Pending' : '✅ Mark Complete'}
                                </button>
                            </form>
                            <a href="<c:url value='/todo/edit?id=${todo.id}'/>" class="btn btn-sm btn-primary">✏️ Edit</a>
                            <form method="post" action="<c:url value='/todo/delete'/>" style="display: inline;" 
                                  onsubmit="return confirm('Are you sure you want to delete this todo item?')">
                                <input type="hidden" name="id" value="${todo.id}">
                                <button type="submit" class="btn btn-sm btn-danger">🗑️ Delete</button>
                            </form>
                        </div>
                    </div>
                </c:forEach>
            </c:when>
            <c:otherwise>
                <div class="no-todos">
                    <h3>No todo items yet!</h3>
                    <p>Click "Create New Todo" to get started.</p>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>




