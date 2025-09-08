<%@ page language="java" contentType="text/html; charset=EUC-KR" pageEncoding="EUC-KR"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:set var="ctp" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html>
<head>
	<meta charset="EUC-KR">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<jsp:include page="/WEB-INF/views/include/bs5.jsp" />
	<title>memberDelete.jsp</title>
</head>
<body>
<p><br/></p>
<div class="container">
	<h2>이곳은 memberDelete.jsp 입니다.</h2>
	<hr/>
	<div>
		<img src="${ctp}/images/5.jpg" width="400px" />
	</div>
	<hr/>
  <div><a href="${ctp}/" class="btn btn-warning">돌아가기</a></div>
</div>
<p><br/></p>
</body>
</html>