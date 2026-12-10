package com.bs.exp4.controller;

import com.bs.exp4.entity.Flower;
import com.bs.exp4.service.CategoryService;
import com.bs.exp4.service.FlowerService;
import com.bs.exp4.service.impl.CategoryServiceImpl;
import com.bs.exp4.service.impl.FlowerServiceImpl;
import com.bs.exp4.util.NumberUtils;
import jakarta.servlet.*;

import java.io.IOException;
import java.math.BigDecimal;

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

        RequestDispatcher dispatcher = servletRequest.getRequestDispatcher("/flowerAdd.jsp");
        dispatcher.forward(servletRequest, servletResponse);

    }
}
