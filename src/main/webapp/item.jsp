<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome shopping!</title>
</head>
<body>
<form action="/dao-project/ShowItemServlet" method="get">

<jsp:include page="/menu.jsp"/>

<h1>商品詳細</h1>

商品番号：<b>${code}</b><br>
商品名：<b>${name}</b><br>
価格(税込)：<b>${price}円</b>
</form>


</body>
</html>