package com.bs.exp4.controller;

import com.bs.exp4.service.CategoryService;
import com.bs.exp4.service.impl.CategoryServiceImpl;
import com.bs.exp4.util.StrUtil;
import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CategoryUpdateDoServlet extends GenericServlet {

    private final CategoryService categoryService;

    public CategoryUpdateDoServlet() {
        this(new CategoryServiceImpl());
    }

    public CategoryUpdateDoServlet(CategoryService categoryService) {
        this.categoryService = categoryService;
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        servletRequest.setCharacterEncoding("utf-8");

        // 获取表单传来的数据
        String categoryIdStr = servletRequest.getParameter("categoryId");
        String categoryName = servletRequest.getParameter("categoryName");
        int categoryId = 0;
        try{
            categoryId = Integer.parseInt(categoryIdStr);
        }catch (Exception e){

        }

        if (StrUtil.isBlank(categoryName)){
            throw new RuntimeException("修改后的分类名称不能为空！");
        }

        boolean res = categoryService.updateCateogry(categoryId,categoryName);

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        if (res){
            response.sendRedirect(request.getContextPath()+"/categoryList");
        }else{
            servletRequest.getRequestDispatcher("/error.jsp?msg=修改分类信息失败").forward(servletRequest,servletResponse);
        }
    }
}
