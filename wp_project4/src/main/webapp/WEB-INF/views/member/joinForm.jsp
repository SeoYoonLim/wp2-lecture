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
	<p class="cls1">회원 가입</p>
	<form action="${pageContext.request.contextPath}/member/insert" method="POST">
		<table align="center">
			<tbody>
				<tr>
					<td width="200"><p align="right">아이디 :</p></td>
					<td width="400"><input type="text" name="id" required /></td>
				</tr>
				<tr>
					<td width="200"><p align="right">비밀번호 :</p></td>
					<td width="400"><input type="password" name="pwd" required /></td>
				</tr>
				<tr>
					<td width="200"><p align="right">이름 :</p></td>
					<td width="400"><input type="text" name="name" required /></td>
				</tr>
				<tr>
					<td width="200"><p align="right">이메일 :</p></td>
					<td width="400"><input type="text" name="email" required /></td>
				</tr>
				<tr align="center">
					<td colspan="2">
						<input type="submit" value="가입하기" />
						<input type="reset" value="초기화" />
					</td>
				</tr>
			</tbody>
		</table>
	</form>
</body>
</html>