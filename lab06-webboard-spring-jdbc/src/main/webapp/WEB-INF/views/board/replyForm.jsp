<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>    
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>    

<c:set var="contextPath" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>답글 쓰기</title>
<style>
	.cls1 {
		font-size: 40px;
		text-align: center;
	}
	.cls2 {
		font-size: 20px;
		text-align: center;
	}
	.cls3 {
		text-decoration: none;
	}
	.hidden {
		display: none;
	}
</style>
<script src="http://code.jquery.com/jquery-latest.min.js"></script>
<script>
	function readURL(input) {
		if (input.files && input.files[0]) {
			var reader = new FileReader();
			reader.onload = function (e) {
				$('#preview').removeClass('hidden');
				$('#preview').attr('src', e.target.result);
			}
			reader.readAsDataURL(input.files[0]);
		}
		else {
			$('#preview').addClass('hidden');
		}
	}
	
	function backToList(obj) {
		obj.action = "${contextPath}/board/listArticles";
		obj.submit();
	}
</script>
</head>
<body>
	<p class="cls1">답글 쓰기</p>
	<form action="${contextPath}/board/addReply" method="POST" enctype="multipart/form-data">
		<input type="hidden" name="parentNO" value="${parentNO}" />
		<table border="0" align="center" width="70%">
			<tr>
				<td align="right">글쓴이:&nbsp; </td>
				<td colspan="2"><input type="text" name="writer" value="${memberID}" size="10" maxlength="100" disabled /></td>
			</tr>
			<tr>
				<td align="right">글 제목:&nbsp; </td>
				<td colspan="2"><input type="text" name="title" size="68" maxlength="500" /></td>
			</tr>
			<tr>
				<td align="right" valign="top"><br>글 내용:&nbsp; </td>
				<td colspan="2"><textarea name="content" rows="10" cols="68" maxlength="4000"></textarea></td>
			</tr>
			<tr>
				<td align="right">이미지 파일:&nbsp; </td>
				<td><input type="file" name="imageFileName" onchange="readURL(this);" /></td>
				<td><img id="preview" src="#" width="200" height="200" class="hidden" /></td>
			</tr>
			<tr>
				<td align="right"></td>
				<td colspan="2">
					<input type="submit" value="답글 등록" />
					<input type="button" value="돌아가기" onclick="backToList(this.form)" />
				</td>
			</tr>			
		</table>
	</form> 
</body>
</html>