<%@ page import="com.bs.exp4.entity.Category" %>
<%@ page import="java.util.List" %><%--
  Created by IntelliJ IDEA.
  User: 33177
  Date: 2026/12/10
  Time: 16:45
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>添加鲜花</title>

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
        <form name="faddFm" method="post" action="flowerAddDo" enctype="multipart/form-data">
            <table>
                <tr>
                    <td>花名</td>
                    <td><input type="text" name="flowerName" maxlength="10" placeholder="请输入鲜花名称" required></td>
                </tr>
                <tr>
                    <td>颜色</td>
                    <td>
                        <input type="radio" name="color" value="red" id="c1"><label for="c1">红色</label>
                        <input type="radio" name="color" value="yellow" id="c2"><label for="c2">黄色</label>
                        <input type="radio" name="color" value="white" id="c3"><label for="c3">白色</label>
                        <input type="radio" name="color" value="blue" id="c4"><label for="c4">蓝色</label>
                        <input type="radio" name="color" value="purple" id="c5"><label for="c5">紫色</label>
                    </td>
                </tr>
                <tr>
                    <td>种类</td>
                    <td>
                        <select name="categoryId" required>
                            <option>请选择鲜花所属的分类</option>
                            <%
                                List<Category> list = (List<Category>) request.getAttribute("category");
                                if (list!=null){
                                    for (Category category : list) {
                            %>
                                        <option value="<%=category.getId()%>">
                                            <%=category.getName()%>
                                        </option>
                            <%
                                    }
                                }
                            %>
                        </select>
                    </td>
                </tr>
                <tr>
                    <td>价格</td>
                    <td><input type="number" name="price" step="0.01" required></td>
                </tr>
                <tr>
                    <td>库存</td>
                    <td><input type="number" name="stock" step="1"></td>
                </tr>
                <tr>
                    <td>图片</td>
                    <td><input type="file" name="photoUrl" accept="image/*"></td>
                </tr>
                <tr>
                    <td>描述</td>
                    <td><textarea name="description" rows="3" placeholder="可以选择在这里添加相关描述或不填"></textarea></td>
                </tr>
            </table>
            <div>
                <input type="button" value="提交" onclick="submitToAdd()">
                <input type="button" value="返回" onclick="location.href='flowerList'">
            </div>
        </form>
    </div>

<script>
    function submitToAdd() {
        document.faddFm.submit();
    }
</script>
</body>
</html>
