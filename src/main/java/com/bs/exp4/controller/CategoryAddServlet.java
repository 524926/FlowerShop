package com.bs.exp4.controller;

import com.bs.exp4.service.CategoryService;
import com.bs.exp4.service.impl.CategoryServiceImpl;
import com.bs.exp4.util.StrUtil;
import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import java.io.IOException;

public class CategoryAddServlet extends GenericServlet {

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        servletRequest.setCharacterEncoding("utf-8");

        servletRequest.getRequestDispatcher("/categoryAdd.jsp").forward(servletRequest,servletResponse);
    }
}
