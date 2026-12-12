<%@ page import="java.util.Map" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="java.net.URLEncoder" %>
<%@ page import="com.bs.exp4.entity.Category" %>
<%@ page import="com.bs.exp4.vo.PageBean" %>
<%@ page import="com.bs.exp4.util.StrUtil" %><%--
  Created by IntelliJ IDEA.
  User: 33177
  Date: 2026/12/10
  Time: 21:22
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>分类管理</title>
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
    String categoryInput = (String) request.getAttribute("categoryName");
    String where = "";
    if (categoryInput != null){
        // 拼接路径参数
        StringBuilder sb = new StringBuilder();
        if (sb.length() > 0) {
            sb.append("&");
        }
        sb.append("category").append("=").append(URLEncoder.encode(categoryInput, "UTF-8"));
        where = sb.toString();
    }
%>
  <div>
    <h1>分类管理</h1>
    <div class="">
      <form action="categoryList" method="post" name="frmSearch">
        种类名：<input type="text" name="categoryName" value="<%=StrUtil.isBlank(categoryInput)?"":categoryInput%>">
        <input type="button" value="搜索" onclick="document.frmSearch.submit()">
      </form>
    </div>
    <form action="categoryList" method="post" name="fm">
      <div>
        <table>
          <thead>
          <tr>
            <th>选择</th>
            <th>分类名称</th>
            <th>创建时间</th>
            <th>更新时间</th>
            <th>操作</th>
          </tr>
          </thead>

          <tbody>
          <%
            PageBean<Category> categoryPageBean = (PageBean<Category>) request.getAttribute("categoryList");
            if (categoryPageBean==null || categoryPageBean.getPageData()==null || categoryPageBean.getPageData().isEmpty()){
          %>
          <tr>
            <td colspan="5">未找到数据。</td>
          </tr>
          <%
          }else{
            for(Category category:categoryPageBean.getPageData()){
          %>
          <tr>
            <td>
              <input type="checkbox" name="checkId" value="<%=category.getId()%>">
            </td>
            <td>
              <%=category.getName()%>
            </td>
            <td>
              <%=category.getCreateTime()%>
            </td>
            <td>
              <%=category.getUpdateTime()%>
            </td>
            <td>
              <input type="button" value="修改" onclick="updateCategory(<%=category.getId()%>)">
              <input type="button" value="删除" onclick="deleteCategory(<%=category.getId()%>)">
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
        当前页为<%=categoryPageBean == null ? 1 : categoryPageBean.getCurrentPage()%>

        共<%=categoryPageBean == null ? 0 : categoryPageBean.getTotalPage()%>页

        每页<%=categoryPageBean == null ? 0 : categoryPageBean.getPageCount()%>条记录

        共<%=categoryPageBean == null ? 0 : categoryPageBean.getTotalCount()%>条
      </div>

      <div>
        <a href="categoryList?currentPage=1&<%=where%>">首页</a>

        <a href="categoryList?currentPage=<%=categoryPageBean == null ? 1 : (categoryPageBean.getCurrentPage() - 1 < 1 ? 1 : categoryPageBean.getCurrentPage() - 1)%>&<%=where%>">上一页</a>

        <a href="categoryList?currentPage=<%=categoryPageBean == null ? 1 : (categoryPageBean.getCurrentPage() + 1 > categoryPageBean.getTotalPage() ? categoryPageBean.getTotalPage() : categoryPageBean.getCurrentPage() + 1)%>&<%=where%>">下一页</a>

        <a href="categoryList?currentPage=<%=categoryPageBean == null ? 1 : categoryPageBean.getTotalPage()%>&<%=where%>">末页</a>
      </div>

      <div>
        跳转至 <input type="text" name="currentPage"> 页
        <input type="submit" value="跳转">
      </div>
    </form>

    <div>
      <input type="button"value="添加分类" onclick="location.href='categoryAdd'">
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
    if (count === 0){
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

  function deleteCategory(categoryId) {
    if (confirm("您确定要删除这个分类吗吗？")) {
      window.location.href = "?categoryId=" + categoryId;
    }
  }

  function updateCategory(categoryId) {
    window.location.href = " ?categoryId=" + categoryId;
  }
</script>
</body>
</html>
