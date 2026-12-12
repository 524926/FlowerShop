package com.bs.exp4.controller;

import com.bs.exp4.service.CategoryService;
import com.bs.exp4.service.impl.CategoryServiceImpl;
import com.bs.exp4.util.StrUtil;
import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CategoryAddDoServlet extends GenericServlet {

    private final CategoryService categoryService;

    public CategoryAddDoServlet() {
        this(new CategoryServiceImpl());
    }

    public CategoryAddDoServlet(CategoryService categoryService) {
        this.categoryService = categoryService;
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        // 获取前端传来的参数
        // 分类名称，？
        String categoryName = servletRequest.getParameter("categoryName");
        if (StrUtil.isBlank(categoryName)){
            throw new RuntimeException("分类名称不能为空！");
        }

        boolean res = categoryService.addCategory(categoryName);

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        if (res){
            // 添加成功，跳转到分页列表
            response.sendRedirect(request.getContextPath()+"/categoryList");
        }else if(!res){
            // 添加失败，跳转到错误页面
            servletRequest.getRequestDispatcher("/error.jsp?msg=调价分类失败").forward(servletRequest,servletResponse);
        }
    }
}
