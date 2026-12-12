package com.bs.exp4.controller;

import com.bs.exp4.entity.Category;
import com.bs.exp4.service.CategoryService;
import com.bs.exp4.service.impl.CategoryServiceImpl;
import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import java.io.IOException;

public class CategoryUpdateServlet extends GenericServlet {

    private final CategoryService categoryService;

    public CategoryUpdateServlet() {
        this(new CategoryServiceImpl());
    }

    public CategoryUpdateServlet(CategoryService categoryService) {
        this.categoryService = categoryService;
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        servletRequest.setCharacterEncoding("utf-8");

        // 获取分类id
        String categoryIdStr = servletRequest.getParameter("categoryId");
        int id = 0;
        try{
            id = Integer.parseInt(categoryIdStr);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        Category category = categoryService.queryCategoryById(id);

        servletRequest.setAttribute("category",category);

        servletRequest.getRequestDispatcher("/categoryUpdate.jsp").forward(servletRequest,servletResponse);

    }
}
