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
	<p class="cls1">회원 정보 수정</p>
	<form action="${pageContext.request.contextPath}/member/update" method="POST">
		<table align="center">
			<tbody>
				<tr>
					<td width="200"><p align="right">아이디 :</p></td>
					<td width="400"><input type="text" name="id" value="${member.id}" readonly /></td>
				</tr>
				<tr>
					<td width="200"><p align="right">비밀번호 :</p></td>
					<td width="400"><input type="password" name="pwd" value="${member.pwd}" required /></td>
				</tr>
				<tr>
					<td width="200"><p align="right">이름 :</p></td>
					<td width="400"><input type="text" name="name" value="${member.name}" required /></td>
				</tr>
				<tr>
					<td width="200"><p align="right">이메일 :</p></td>
					<td width="400"><input type="text" name="email" value="${member.email}" required /></td>
				</tr>
				<tr>
					<td width="200"><p align="right">가입일 :</p></td>
					<td width="400"><input type="text" name="joinDate" value="${member.joinDate}" readonly /></td>
				</tr>
				<tr align="center">
					<td colspan="2">
						<input type="submit" value="수정하기" />
						<input type="button" value="돌아가기" onclick="history.go(-1)" />
					</td>
				</tr>
			</tbody>
		</table>
	</form>
</body>
</html>