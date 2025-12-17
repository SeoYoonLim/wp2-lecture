<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>    
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>    

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원 정보 목록</title>
<style>
	.cls1 {
		font-size: 40px;
		text-align: center;
	}
	.cls2 {
		font-size: 20px;
		text-align: center;
	}
</style>
</head>
<body>
	<p class="cls1">회원 정보</p>
	<table align="center" border="1" width="80%">
		<thead>
			<tr align="center" bgcolor="lightgreen">
				<td width="5%"><b>아이디</b></td>
				<td width="5%"><b>비밀번호</b></td>
				<td width="5%"><b>이름</b></td>
				<td width="5%"><b>이메일</b></td>
				<td width="5%"><b>가입일</b></td>
				<td width="5%"><b>관리 기능</b></td>
			</tr>
		</thead>
		<tbody>
		<c:choose>
			<c:when test="${empty memberList}">
				<tr align="center">
					<td colspan=5>등록된 회원이 없습니다.</td>
				</tr>
			</c:when>
			<c:when test="${!empty memberList}">
				<c:forEach var="mem" items="${memberList}">
					<tr align="center">
						<td>${mem.id}</td>
						<td>${mem.pwd}</td>
						<td>${mem.name}</td>
						<td>${mem.email}</td>
						<td><fmt:formatDate pattern="yyyy-MM-dd hh:mm:ss" type="both" value="${mem.joinDate}" /></td>
						<td>
							<input type="button" value="수정" onclick="location.href='update_form?id=${mem.id}';" />
							<input type="button" value="삭제" onclick="location.href='delete?id=${mem.id}';" />
						</td>
					</tr>
				</c:forEach>
			</c:when>
		</c:choose>
		</tbody>
	</table>
	<div>
		<a href="join"><p class="cls2">회원 가입하기</p></a>
	</div>
</body>
</html>