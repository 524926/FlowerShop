<%@ page import="com.bs.exp4.entity.Category" %><%--
  Created by IntelliJ IDEA.
  User: 33177
  Date: 2026/12/12
  Time: 15:39
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>分类信息修改</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<%
    Category category =(Category)request.getAttribute("category");
    String name = category.getName();
%>
    <div>
        <form method="post" action="categoryUpdateDo">
            <table>
                <tr>
                    <input type="hidden" name="categoryId" value="<%=category.getId()%>">
                    <td>分类名称：</td>
                    <td><input type="text" name="categoryName" value="<%=name%>" maxlength="20" required></td>
                </tr>
            </table>
            <div>
                <input type="submit" value="提交">
                <input type="button" value="返回" onclick="location.href='categoryList'">
            </div>
        </form>
    </div>
</body>
</html>
