package com.bs.exp4.service.impl;

import com.bs.exp4.dao.CategoryDao;
import com.bs.exp4.dao.impl.CategoryDaoImpl;
import com.bs.exp4.entity.Category;
import com.bs.exp4.service.CategoryService;

import java.util.List;

public class CategoryServiceImpl implements CategoryService {
    private final CategoryDao categoryDao;

    public CategoryServiceImpl() {
        this(new CategoryDaoImpl());
    }

    public CategoryServiceImpl(CategoryDao categoryDao) {
        this.categoryDao = categoryDao;
    }

    @Override
    public List<Category> queryAllCategories() {
        List<Category> list = categoryDao.queryAllCategoris();
        return list;
    }
}
