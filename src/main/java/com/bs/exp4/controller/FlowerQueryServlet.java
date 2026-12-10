package com.bs.exp4.controller;

import com.bs.exp4.entity.Flower;
import com.bs.exp4.entity.vo.PageBean;
import com.bs.exp4.service.FlowerService;
import com.bs.exp4.service.impl.FlowerServiceImpl;
import com.bs.exp4.util.ConstantUtil;
import jakarta.servlet.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class FlowerQueryServlet extends GenericServlet {

    private final FlowerService flowerService;

    public FlowerQueryServlet() {
        this(new FlowerServiceImpl());
    }

    public FlowerQueryServlet(FlowerService flowerService) {
        this.flowerService = flowerService;
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        // 设置字符编码格式为utf-8
        servletRequest.setCharacterEncoding("utf-8");

        // 1.从表单中取出需要的数据
        // 条件查询鲜花的条件：分类、名称
        String flowerName = servletRequest.getParameter("flowerName");
        String category = servletRequest.getParameter("category");
        // 实现分页查询要获取当前页码
        String strCurrentPage = servletRequest.getParameter("currentPage");

        // 2.将取出来的参数进行保存，留给前端的搜索栏进行数据回显
        Map<Object,Object> paras = new HashMap<>();
        if (flowerName != null && !flowerName.trim().isEmpty()){
            paras.put("flowerName",flowerName);
        }
        if (category != null && !category.trim().isEmpty()){
            paras.put("category",category);
        }
        servletRequest.setAttribute("paras",paras);

        // 3.解析表单传来的当前页数
        int currentPage = 1;
        try {
            currentPage = Integer.parseInt(strCurrentPage);
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }

        // 4.查询数据
        // todo 这里把页面查询条数和排序条件写死了
        PageBean<Flower> flowerList = flowerService.queryFlowerList(flowerName,category,currentPage, ConstantUtil.DEFAULT_PAGE_COUNT, ConstantUtil.ORDER_BY);

        // 5.将查到的数据保存到request里面
        servletRequest.setAttribute("flowerList",flowerList);

        // 6.请求转发
        servletRequest.getRequestDispatcher("/flowerList.jsp").forward(servletRequest,servletResponse);
    }
}
