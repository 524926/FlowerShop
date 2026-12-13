package com.bs.exp4.controller;

import com.bs.exp4.entity.Flower;
import com.bs.exp4.service.FlowerService;
import com.bs.exp4.service.impl.FlowerServiceImpl;
import com.bs.exp4.util.NumberUtil;
import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;

public class FlowerAddDoServelt extends GenericServlet {

    private final FlowerService flowerService;

    public FlowerAddDoServelt() {
        this(new FlowerServiceImpl());
    }

    public FlowerAddDoServelt(FlowerService flowerService) {
        this.flowerService = flowerService;
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        servletRequest.setCharacterEncoding("utf-8");

        // 1.接收前端传来的参数---花名、颜色、种类（选）、价格、描述、图片（上传）、库存
        String flowerName = servletRequest.getParameter("flowerName");
        String color = servletRequest.getParameter("color");
        String strCategoryId = servletRequest.getParameter("categoryId");//id
        int categoryId = 0;
        try{
            categoryId = Integer.parseInt(strCategoryId);
        }catch (Exception e){
            e.printStackTrace();
            servletRequest.getRequestDispatcher("/error.jsp?msg=出错了！请稍后再试。").forward(servletRequest,servletResponse);
        }
        String strPrice = servletRequest.getParameter("price");
        BigDecimal price = NumberUtil.toBigDecimal(strPrice);
        if (price==null){
            servletRequest.getRequestDispatcher("/error.jsp?msg=出错了！请稍后再试。").forward(servletRequest,servletResponse);
        }
        String description = servletRequest.getParameter("description");
        String photoUrl = servletRequest.getParameter("photoUrl");
        String strStock = servletRequest.getParameter("stock");
        int stock = -1;
        try {
            stock = Integer.parseInt(strStock);
        }catch (Exception e){
            e.printStackTrace();
            servletRequest.getRequestDispatcher("/error.jsp?msg=出错了！请稍后再试。").forward(servletRequest,servletResponse);
        }

        Flower flower = new Flower();
        flower.setName(flowerName);
        flower.setColor(color);
        flower.setCategoryId(categoryId);
        flower.setDescription(description);
        flower.setPrice(price);
        flower.setPhotoUrl(photoUrl);
        flower.setStock(stock);
        flower.setStatus(true);

        //2.业务处理
        boolean res = flowerService.addFlower(flower);

        if (res){
            HttpServletRequest request = (HttpServletRequest) servletRequest;
            HttpServletResponse response = (HttpServletResponse) servletResponse;
            response.sendRedirect(request.getContextPath()+"/flowerList");
        }else {
            servletRequest.getRequestDispatcher("/error.jsp?msg=出错了！请稍后再试。").forward(servletRequest,servletResponse);
        }
    }
}
