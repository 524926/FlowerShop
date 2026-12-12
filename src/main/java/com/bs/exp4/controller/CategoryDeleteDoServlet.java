package com.bs.exp4.controller;

import com.bs.exp4.service.CategoryService;
import com.bs.exp4.service.impl.CategoryServiceImpl;
import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CategoryDeleteDoServlet  extends GenericServlet {

    private final CategoryService categoryService;

    public CategoryDeleteDoServlet() {
        this(new CategoryServiceImpl());
    }

    public CategoryDeleteDoServlet(CategoryService categoryService) {
        this.categoryService = categoryService;
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        servletRequest.setCharacterEncoding("utf-8");

        String categoryIdStr = servletRequest.getParameter("categoryId");
        int categoryId = 0;
        try{
            categoryId = Integer.parseInt(categoryIdStr);
        }catch (Exception e){
            e.printStackTrace();
        }

        boolean res = categoryService.deleteCategoryById(categoryId);

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        if (res){
            response.sendRedirect(request.getContextPath()+"/categoryList");
        }else{
            servletRequest.getRequestDispatcher("/error.jsp?msg=删除分类失败").forward(request,response);
        }
    }
}
