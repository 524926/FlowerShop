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

    <style>
        table {
            border-collapse: collapse;   /* 关键：合并相邻边框，不然会双线 */
            width: 90%;
            margin: 20px auto;
        }
        th, td {
            border: 1px solid #333;      /* 每个单元格都加边框 */
            padding: 8px;
            text-align: center;
        }
        th {
            background-color: #f2f2f2;   /* 表头灰底，好看点 */
        }
    </style>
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
