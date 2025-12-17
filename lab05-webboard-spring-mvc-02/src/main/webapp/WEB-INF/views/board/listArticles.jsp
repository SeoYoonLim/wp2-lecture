<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>    
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>    
<%@ taglib uri="http://com.wp2.webboard/mymathlib" prefix="my" %>    

<c:set var="contextPath" value="${pageContext.request.contextPath}" />
<c:set var="totalPages" value="${my:floorDiv(articlePageMap.totalArticles,articlesPerPage) + (my:floorMod(articlePageMap.totalArticles,articlesPerPage) > 0 ? 1 : 0)}" />
<c:set var="totalSections" value="${my:floorDiv(totalPages,pagesPerSection) + (my:floorMod(totalPages,pagesPerSection) > 0 ? 1 : 0)}" />

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>게시글 목록</title>
<style>
	.cls1 {
		font-size: 40px;
		text-align: center;
	}
	.cls2 {
		font-size: 25px;
		text-align: center;
	}
	.cls3 {
		font-size: 15px;
		text-align: center;
	}
	.no_deco {
		text-decoration: none;
	}
	.sel_page {
		color: red;
		text-decoration: none;
	}
</style>
</head>
<body>
	<p class="cls1">게시글 목록</p>
	<table align="center" border="1" width="80%">
		<thead>
			<tr height="10" align="center" bgcolor="lightgreen">
				<td>글번호</td>
				<td>작성자</td>
				<td>제목</td>
				<td>작성일</td>
			</tr>
		</thead>
		<tbody>
		<c:choose>
			<c:when test="${empty articlePageMap.articleList}">
				<tr align="center">
					<td colspan=4>등록된 게시글이 없습니다.</td>
				</tr>
			</c:when>
			<c:when test="${!empty articlePageMap.articleList}">
				<c:forEach var="article" items="${articlePageMap.articleList}" varStatus="listStatus">
					<tr align="center">
						<td width="5%">${listStatus.count}</td>
						<td width="10%">${article.id}</td>
						<td width="25%" align="left">
						<c:choose>
							<c:when test="${article.level > 1}">
								<c:forEach begin="1" end="${article.level}" step="1">
									<span style="padding-left: 20px;"></span>
								</c:forEach>
								<span style="font-size: 12px">[답변]</span>
								<a class="cls3" href="${contextPath}/board/viewArticle?articleNO=${article.articleNO}">
									${article.title}
								</a>
							</c:when>
							<c:otherwise>
								<a class="cls3" href="${contextPath}/board/viewArticle?articleNO=${article.articleNO}">
									${article.title}
								</a>
							</c:otherwise>
						</c:choose>
						</td>
						<td width="10%"><fmt:formatDate pattern="yyyy-MM-dd hh:mm:ss" value="${article.writeDate}" /></td>
					</tr>
				</c:forEach>
			</c:when>
		</c:choose>
		</tbody>
	</table>
	<div class="cls3">
		<c:if test="${articlePageMap.totalArticles > 0}">
			<c:choose>
				<c:when test="${articlePageMap.section < totalSections}">
					<c:set var="endPage" value="${articlePageMap.section * pagesPerSection}" />
					<c:set var="startPage" value="${endPage - (pagesPerSection - 1)}" />
					<c:if test="${startPage != 1}">
						<a class="no_deco" href="${contextPath}/board/listArticles?section=${articlePageMap.section-1}&page=${1}">prev</a>&nbsp;
					</c:if>
					<c:forEach var="page" begin="${startPage}" end="${endPage}" step="1">
						<a class="${my:floorMod(page,pagesPerSection) == articlePageMap.page ? 'sel_page' : 'no_deco'}" 
							href="${contextPath}/board/listArticles?section=${articlePageMap.section}&page=${page%10}">${page}</a>&nbsp;
					</c:forEach>
					<a class="no_deco" href="${contextPath}/board/listArticles?section=${articlePageMap.section+1}&page=${1}">next</a>&nbsp;
				</c:when>
				<c:when test="${articlePageMap.section == totalSections}">
					<c:set var="startPage" value="${(articlePageMap.section-1) * pagesPerSection + 1}" />
					<c:set var="endPage" value="${totalPages}" />
					<c:if test="${startPage != 1}">
						<a class="no_deco" href="${contextPath}/board/listArticles?section=${articlePageMap.section-1}&page=${1}">prev</a>&nbsp;
					</c:if>
					<c:forEach var="page" begin="${startPage}" end="${endPage}" step="1">
						<a class="${my:floorMod(page,pagesPerSection) == articlePageMap.page ? 'sel_page' : 'no_deco'}" 
							href="${contextPath}/board/listArticles?section=${articlePageMap.section}&page=${page%10}">${page}</a>&nbsp;
					</c:forEach>
				</c:when>
			</c:choose>
		</c:if>
	</div>
	<div>
		<p class="cls2"><a href="${contextPath}/board/articleForm">글 쓰기</a></p>
	</div>	
</body>
</html>