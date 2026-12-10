package com.bs.exp4.service.impl;

import com.bs.exp4.dao.FlowerDao;
import com.bs.exp4.dao.impl.FlowerDaoImpl;
import com.bs.exp4.entity.Flower;
import com.bs.exp4.entity.vo.PageBean;
import com.bs.exp4.service.FlowerService;
import com.bs.exp4.util.ConstantUtil;

import java.util.HashMap;
import java.util.Map;

public class FlowerServiceImpl implements FlowerService {
    private final FlowerDao flowerDao;

    public FlowerServiceImpl() {
        this(new FlowerDaoImpl());
    }

    public FlowerServiceImpl(FlowerDao flowerDao) {
        this.flowerDao = flowerDao;
    }

    @Override
    public PageBean<Flower> queryFlowerList(String flowerName, String category, int currentPage, int pageCount, String orderBy) {
        // 进行数据校验
        if (currentPage <= 0){
            currentPage = ConstantUtil.DEFAULT_PAGE;
        }
        if (pageCount <= 0){
            pageCount = ConstantUtil.DEFAULT_PAGE_COUNT;
        }
        // 校验查询条件是否非空
        // 如果非空，加入到 map条件集合中
        Map<Object,Object> map = new HashMap<>();
        if (flowerName!=null && !flowerName.trim().isEmpty()){
            map.put("flowerName",flowerName.trim());
        }
        if (category!=null && !category.trim().isEmpty()){
            map.put("category",category.trim());
        }
        // todo 这里缺少对orderby的校验，不能不管，但是因为前面没有写接收orderby的逻辑，暂且先不处理
        // 查询
        return flowerDao.queryFlowerList(map,currentPage,pageCount,orderBy);
    }
}
