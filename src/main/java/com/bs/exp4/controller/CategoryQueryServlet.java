package com.bs.exp4.controller;

import com.bs.exp4.entity.Category;
import com.bs.exp4.entity.Flower;
import com.bs.exp4.service.CategoryService;
import com.bs.exp4.service.impl.CategoryServiceImpl;
import com.bs.exp4.util.ConstantUtil;
import com.bs.exp4.vo.PageBean;
import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import java.io.IOException;

public class CategoryQueryServlet extends GenericServlet {
    private final CategoryService categoryService;

    public CategoryQueryServlet() {
        this(new CategoryServiceImpl());
    }

    public CategoryQueryServlet(CategoryService categoryService) {
        this.categoryService = categoryService;
    }


    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        servletRequest.setCharacterEncoding("utf-8");
        // 接收前端参数
        String categoryName = servletRequest.getParameter("categoryName");
        String strCurrentPage = servletRequest.getParameter("currentPage");
        if (categoryName!=null&&!categoryName.isEmpty()){
            servletRequest.setAttribute("categoryName",categoryName);
        }

        int currentPage = 1;
        try {
            currentPage = Integer.parseInt(strCurrentPage);
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }

        PageBean<Category> categoryList = categoryService.queryCategoryList(categoryName,currentPage, ConstantUtil.DEFAULT_PAGE_COUNT, ConstantUtil.ORDER_BY);

        // 5.将查到的数据保存到request里面
        servletRequest.setAttribute("categoryList",categoryList);

        // 6.请求转发
        servletRequest.getRequestDispatcher("/categoryList.jsp").forward(servletRequest,servletResponse);
    }
}
