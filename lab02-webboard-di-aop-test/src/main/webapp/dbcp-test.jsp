<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, javax.sql.*, javax.naming.*" %>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
	Context envContext = (Context)(new InitialContext()).lookup("java:/comp/env");
	DataSource dataSource = (DataSource)envContext.lookup("jdbc/h2");
	
	Connection conn = dataSource.getConnection();
	
	if (conn != null) {
		out.println("데이터베이스 연결 성공...");
		conn.close();
	}
	else {
		out.println("데이터베이스 연결 실패...");
	}
%>
</body>
</html>