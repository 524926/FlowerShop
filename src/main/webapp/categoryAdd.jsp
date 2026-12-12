<%--
  Created by IntelliJ IDEA.
  User: 33177
  Date: 2026/12/12
  Time: 15:06
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>添加分类</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div>
        <form name="fm" method="post" action="categoryAddDo">
            <table>
                <tr>
                    <td>分类名称：</td>
                    <td><input type="text" name="categoryName" maxlength="20" placeholder="请输入分类名称" required></td>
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
