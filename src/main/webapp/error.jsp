<%--
  Created by IntelliJ IDEA.
  User: 33177
  Date: 2026/12/12
  Time: 15:33
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>错误页面</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <h1><%=request.getParameter("msg")%></h1>
</body>
</html>
