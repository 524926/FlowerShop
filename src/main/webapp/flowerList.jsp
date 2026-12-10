<%@ page import="java.util.Map" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="java.util.Set" %>
<%@ page import="java.net.URLEncoder" %>
<%@ page import="com.bs.exp4.entity.vo.PageBean" %>
<%@ page import="com.bs.exp4.entity.Flower" %><%--
  Created by IntelliJ IDEA.
  User: 33177
  Date: 2026/12/9
  Time: 18:41
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>鲜花列表</title>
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
<%
    Map<String,Object> paras = (HashMap)request.getAttribute("paras");
    String flowerName = "";
    String category = "";
    String where = "";
    if (paras != null){
        flowerName = paras.get("flowerName") == null ? "" : paras.get("flowerName").toString();
        category = paras.get("category") == null ? "" : paras.get("category").toString();

        // 拼接路径参数
        Set<String> keySet = paras.keySet();
        StringBuilder sb = new StringBuilder();
        for (String key : keySet) {
            if (sb.length() > 0) sb.append("&");
            sb.append(key).append("=").append(URLEncoder.encode(paras.get(key).toString(), "UTF-8"));
        }
        where = sb.toString();
    }
%>
<div>
    <h1>鲜花管理</h1>
    <div class="">
        <form action="flowerList" method="post" name="frmSearch">
            种类名：<input type="text" name="category" value="<%=category%>">
            鲜花名：<input type="text" name="flowerName" value="<%=flowerName%>">
            <input type="button" value="搜索" onclick="document.frmSearch.submit()">
        </form>
    </div>

    <form action="flowerList" method="post" name="fm">
        <div>
            <table>
                <thead>
                <tr>
                    <th>选择</th>
                    <th>花名</th>
                    <th>颜色</th>
                    <th>种类</th>
                    <th>价格</th>
                    <th>描述</th>
                    <th>图片</th>
                    <th>库存</th>
                    <th>操作</th>
                </tr>
                </thead>
                <tbody>
                <%
                    PageBean<Flower> flowerPageBean = (PageBean<Flower>) request.getAttribute("flowerList");
                    if (flowerPageBean==null || flowerPageBean.getPageData()==null || flowerPageBean.getPageData().isEmpty()){
                %>
                <tr>
                    <td colspan="9">未找到数据。</td>
                </tr>
                <%
                    }else{
                        for(Flower flower:flowerPageBean.getPageData()){
                %>
                <tr>
                    <td>
                        <input type="checkbox" name="checkId" value="<%=flower.getId()%>">
                    </td>
                    <td>
                        <%=flower.getName()%>
                    </td>
                    <td>
                        <%=(flower.getColor()==null||flower.getColor().isEmpty())?"暂不确定":flower.getColor()%>
                    </td>
                    <td>
                        <%=flower.getCategoryName()%>
                    </td>
                    <td>
                        <%=flower.getPrice()%>
                    </td>
                    <td>
                        <%=(flower.getDescription()==null||flower.getDescription().isEmpty())?"暂无相关描述":flower.getDescription()%>
                    </td>
                    <td>
                        <%=(flower.getPhotoUrl()==null||flower.getPhotoUrl().isEmpty())?"暂无图片":flower.getPhotoUrl()%>
                    </td>
                    <td>
                        <%=flower.getStock()%>
                    </td>
                    <td>
                        <input type="button" value="修改" onclick="updateFlower(<%=flower.getId()%>)">
                        <input type="button" value="删除" onclick="deleteFlower(<%=flower.getId()%>)">
                    </td>
                </tr>
                <%
                        }
                    }
                %>
                </tbody>
            </table>
        </div>

        <div>
            <input type="hidden" name="where" value="<%=where%>">
            <input type="checkbox" onclick="selectAll(this)"> 全选
            <input type="button" value="批量删除" onclick="deleteMore()">
        </div>

        <div>
            当前页为<%=flowerPageBean == null ? 1 : flowerPageBean.getCurrentPage()%>

            共<%=flowerPageBean == null ? 0 : flowerPageBean.getTotalPage()%>页

            每页<%=flowerPageBean == null ? 0 : flowerPageBean.getPageCount()%>条记录

            共<%=flowerPageBean == null ? 0 : flowerPageBean.getTotalCount()%>条
        </div>

        <div>
            <a href="flowerList?currentPage=1&<%=where%>">首页</a>

            <a href="flowerList?currentPage=<%=flowerPageBean == null ? 1 : (flowerPageBean.getCurrentPage() - 1 < 1 ? 1 : flowerPageBean.getCurrentPage() - 1)%>&<%=where%>">上一页</a>

            <a href="flowerList?currentPage=<%=flowerPageBean == null ? 1 : (flowerPageBean.getCurrentPage() + 1 > flowerPageBean.getTotalPage() ? flowerPageBean.getTotalPage() : flowerPageBean.getCurrentPage() + 1)%>&<%=where%>">下一页</a>

            <a href="flowerList?currentPage=<%=flowerPageBean == null ? 1 : flowerPageBean.getTotalPage()%>&<%=where%>">末页</a>
        </div>

        <div>
            跳转至 <input type="text" name="currentPage"> 页
            <input type="submit" value="跳转">
        </div>
    </form>

    <div>
        <input type="button"value="添加鲜花" onclick="location.href='flowerAdd'">
    </div>
</div>

<script>
    function selectAll(currentCheck){
        let ids = document.getElementsByName("checkId")
        for (let i = 0; i < ids.length; i++) {
            ids[i].checked = currentCheck.checked
        }
    }

    function deleteMore() {
        let ids = document.getElementsByName("checkId")
        let count = 0
        for (let i = 0; i < ids.length; i++) {
            if (ids[i].checked){
                count += 1
            }
        }
        if (count == 0){
            alert("没有选择要删除的数据，请选择!")
            return false
        }
        if (!confirm("您选择了："+count+"条数据，确定删除吗？")){
            return
        }
        document.fm.method = "post"
        document.fm.action = ""
        document.fm.submit()
    }

    function deleteFlower(flowerId) {
        if (confirm("您确定要删除这本图书吗？")) {
            window.location.href = "?flowerId=" + flowerId;
        }
    }

    function updateflower(flowerId) {
        window.location.href = " ?flowerId=" + flowerId;
    }
</script>
</body>
</html>
