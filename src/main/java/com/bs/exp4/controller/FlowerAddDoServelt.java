package com.bs.exp4.controller;

import com.bs.exp4.entity.Flower;
import com.bs.exp4.service.FlowerService;
import com.bs.exp4.service.impl.FlowerServiceImpl;
import com.bs.exp4.util.NumberUtils;
import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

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

        // 1.接受前端传来的参数---花名、颜色、种类（选）、价格、描述、图片（上传）、库存
        String flowerName = servletRequest.getParameter("flowerName");
        String color = servletRequest.getParameter("color");
        String strCategory = servletRequest.getParameter("category");//id
        int categoryId = Integer.parseInt(strCategory);
        String strPrice = servletRequest.getParameter("price");
        BigDecimal price = NumberUtils.toBigDecimal(strPrice);
        if (price==null){
            throw new IllegalArgumentException("错误：价格输入有误，请检查！");
        }
        String description = servletRequest.getParameter("description");
        String photoUrl = servletRequest.getParameter("photoUrl");
        String strStock = servletRequest.getParameter("stock");
        int stock = Integer.parseInt(strStock);

        Flower flower = new Flower();
        flower.setName(flowerName);
        flower.setColor(color);
        flower.setCategoryId(categoryId);
        flower.setDescription(description);
        flower.setPrice(price);
        flower.setPhotoUrl(photoUrl);
        flower.setStock(stock);

        // 2.业务处理
        //int result = flowerService.addFlower(flower);

    }
}
