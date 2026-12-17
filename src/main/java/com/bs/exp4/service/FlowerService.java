package com.bs.exp4.service;

import com.bs.exp4.entity.Flower;
import com.bs.exp4.vo.PageBean;

public interface FlowerService {
    PageBean<Flower> queryFlowerList(String flowerName, String category, int currentPage, int defaultPageCount, String orderBy);

    boolean addFlower(Flower flower);

    boolean updatePhotoUrl(int flowerId, String url);
}
