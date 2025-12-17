<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>    
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>    

<c:set var="contextPath" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>게시글 상세보기</title>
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
<script>
	function modify_article(obj) {
		obj.action = "${contextPath}/board/modifyArticle";
		obj.submit();
	}

	function remove_article(url, articleNO) {
		var form = document.createElement("form");
		form.setAttribute("method", "POST");
		form.setAttribute("action", url);
		
		var articleNOInput = document.createElement("input");
		articleNOInput.setAttribute("type", "hidden");
		articleNOInput.setAttribute("name", "articleNO");
		articleNOInput.setAttribute("value", articleNO);
		
		form.appendChild(articleNOInput);
		document.body.appendChild(form);
		
		form.submit();
	}
	
	function get_reply_form(url, parentNO) {
		var form = document.createElement("form");
		form.setAttribute("method", "POST");
		form.setAttribute("action", url);
		
		var parentNOInput = document.createElement("input");
		parentNOInput.setAttribute("type", "hidden");
		parentNOInput.setAttribute("name", "parentNO");
		parentNOInput.setAttribute("value", parentNO);
		
		form.appendChild(parentNOInput);
		document.body.appendChild(form);
		
		form.submit();
	}
	
	function backToList(obj) {
		obj.action = "${contextPath}/board/listArticles";
		obj.submit();
	}
	
	function enable_modify_mode() {
		document.getElementById("i_title").disabled = false;
		document.getElementById("i_content").disabled = false;
		document.getElementById("i_imageFileName").disabled = false;
		document.getElementById("view_btns").classList.add('hidden');
		document.getElementById("modify_btns").classList.remove('hidden');
	}
</script>
</head>
<body>
	<p class="cls1">글 상세보기</p>
	<form name="formModify" method="POST" enctype="multipart/form-data">
	<input type="hidden" name="articleNO" value="${article.articleNO}" />
	<input type="hidden" name="originalFileName" value="${article.imageFileName}"/>
	<table border="0" align="center" width="50%">
		<tr>
			<td width="20%" align="center" bgcolor="#FF9933">글번호</td>
			<td><input type="text" name="articleNO" value="${article.articleNO}" disabled /></td>
		</tr>
		<tr>
			<td width="20%" align="center" bgcolor="#FF9933">작성자 ID</td>
			<td><input type="text" name="id" value="${article.id}" disabled /></td>
		</tr>
		<tr>
			<td width="20%" align="center" bgcolor="#FF9933">제목</td>
			<td><input type="text" name="title" value="${article.title}" id="i_title" disabled /></td>
		</tr>
		<tr>
			<td width="20%" align="center" bgcolor="#FF9933">내용</td>
			<td><textarea name="content" rows="20" cols="60" id="i_content" disabled>${article.content}</textarea></td>
		</tr>
		<tr>
			<td width="20%" align="center" bgcolor="#FF9933" rowspan="2">첨부 이미지</td>
			<c:choose>
				<c:when test="${empty article.imageFileName}">
					<td><span style="padding-left: 30px;">첨부 이미지가 없음</span></td>
				</c:when>
				<c:when test="${!empty article.imageFileName}">
					<td><img src="${contextPath}/download?imageFileName=${article.imageFileName}&articleNO=${article.articleNO}" 
							id="preview" width="200" height="200" /></td>
				</c:when>
			</c:choose>
		</tr>
		<tr>
		    <td>
		       <input type="file" name="imageFileName" id="i_imageFileName" disabled onchange="readURL(this);" />
		    </td>
    	</tr>
		<tr>
			<td width="20%" align="center" bgcolor="#FF9933">작성일</td>
			<td><input type="text" name="writeDate" value="${article.writeDate}" disabled /></td>
		</tr>
		<tr id="modify_btns" class="hidden">
			<td colspan="2" style="padding-left:200px; padding-top: 20px;">
				<input type="button" value="수정하기" onclick="modify_article(formModify)"/>
				<input type="button" value="취소" onclick="backToList(this.form)" />
			</td>
		</tr>			
		<tr id="view_btns" >
			<td colspan="2" style="padding-left:200px; padding-top: 20px;">
				<input type="button" value="수정하기" onclick="enable_modify_mode()" />
				<input type="button" value="삭제하기" 
					onclick="remove_article('${contextPath}/board/removeArticle', ${article.articleNO})" />
				<input type="button" value="답글쓰기"
 					onclick="get_reply_form('${contextPath}/board/replyForm', ${article.articleNO})" />
				<input type="button" value="목록보기" onclick="backToList(this.form)" />
			</td>
		</tr>			
	</table>
	</form>	
</body>
</html>