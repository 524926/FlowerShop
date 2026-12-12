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

public class CategoryDeleteMoreDoServlet extends GenericServlet {

    private final CategoryService categoryService;

    public CategoryDeleteMoreDoServlet() {
        this(new CategoryServiceImpl());
    }

    public CategoryDeleteMoreDoServlet(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        servletRequest.setCharacterEncoding("utf-8");

        String[] ids = servletRequest.getParameterValues("checkId");

        int[] categoryIds = new int[ids.length];
        try{
            for (int i = 0; i < ids.length; i++) {
                categoryIds[i] = Integer.parseInt(ids[i]);
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        boolean res = categoryService.deleteCategoriesBatch(categoryIds);

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        if (res){
            response.sendRedirect(request.getContextPath()+"/categoryList");
        }else{
            servletRequest.getRequestDispatcher("/error.jsp?msg=批量删除分类失败").forward(request,response);
        }

    }
}
