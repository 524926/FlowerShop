package com.bs.exp4.dao;

import com.bs.exp4.entity.Flower;
import com.bs.exp4.vo.PageBean;

import java.util.Map;

public interface FlowerDao {

    // 分页查询鲜花列表
    PageBean<Flower> queryFlowerList(Map<Object, Object> map, int currentPage, int pageCount, String orderBy);

    boolean addFlower(Flower flower);

    boolean updatePhotoUrl(int flowerId, String photoUrl);
}
