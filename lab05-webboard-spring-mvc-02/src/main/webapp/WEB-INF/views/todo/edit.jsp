<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Todo - Simple Todo Web Application</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 600px;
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
        .form-group {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
            color: #333;
        }
        input[type="text"], textarea {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 5px;
            font-size: 14px;
            box-sizing: border-box;
        }
        textarea {
            height: 100px;
            resize: vertical;
        }
        input[type="checkbox"] {
            margin-right: 10px;
            transform: scale(1.2);
        }
        .checkbox-group {
            display: flex;
            align-items: center;
            margin-bottom: 20px;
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
        .btn-secondary {
            background-color: #6c757d;
            color: white;
        }
        .btn-group {
            text-align: center;
            margin-top: 30px;
        }
        .required {
            color: red;
        }
        .todo-info {
            background-color: #f8f9fa;
            padding: 15px;
            border-radius: 5px;
            margin-bottom: 20px;
            font-size: 14px;
            color: #666;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>✏️ Edit Todo</h1>
        
        <c:if test="${todo != null}">
            <div class="todo-info">
                <strong>Todo ID:</strong> ${todo.id}<br>
                <strong>Created:</strong> ${todo.createdAt}<br>
                <c:if test="${todo.updatedAt != null}">
                    <strong>Last Updated:</strong> ${todo.updatedAt}
                </c:if>
            </div>
            
            <form method="post" action="<c:url value='/todo/edit'/>">
                <input type="hidden" name="id" value="${todo.id}">
                
                <div class="form-group">
                    <label for="item">Todo Item <span class="required">*</span></label>
                    <input type="text" id="item" name="item" required maxlength="100" 
                           value="${todo.item}">
                </div>
                
                <div class="form-group">
                    <label for="description">Description</label>
                    <textarea id="description" name="description" maxlength="1500">${todo.description}</textarea>
                </div>
                
                <div class="checkbox-group">
                    <input type="checkbox" id="status" name="status" value="true" ${todo.status ? 'checked' : ''}>
                    <label for="status">Mark as completed</label>
                </div>
                
                <div class="btn-group">
                    <button type="submit" class="btn btn-primary">Update Todo</button>
                    <a href="<c:url value='/todo/list'/>" class="btn btn-secondary">Cancel</a>
                </div>
            </form>
        </c:if>
        
        <c:if test="${todo == null}">
            <div style="text-align: center; color: #dc3545;">
                <h3>Todo not found!</h3>
                <p>The requested todo item could not be found.</p>
                <a href="<c:url value='/todo/list'/>" class="btn btn-secondary">Back to List</a>
            </div>
        </c:if>
    </div>
</body>
</html>




