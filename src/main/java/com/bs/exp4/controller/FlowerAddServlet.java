package com.bs.exp4.controller;

import com.bs.exp4.service.CategoryService;
import com.bs.exp4.service.impl.CategoryServiceImpl;
import jakarta.servlet.*;

import java.io.IOException;

public class FlowerAddServlet extends GenericServlet {
    private final CategoryService categoryService;

    public FlowerAddServlet() {
        this(new CategoryServiceImpl());
    }

    public FlowerAddServlet(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        servletRequest.setCharacterEncoding("utf-8");

        servletRequest.setAttribute("category", categoryService.queryAllCategories());

        servletRequest.getRequestDispatcher("/flowerAdd.jsp").forward(servletRequest, servletResponse);

    }
}
