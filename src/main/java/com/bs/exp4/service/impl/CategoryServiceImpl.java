package com.bs.exp4.service.impl;

import com.bs.exp4.dao.CategoryDao;
import com.bs.exp4.dao.impl.CategoryDaoImpl;
import com.bs.exp4.entity.Category;
import com.bs.exp4.service.CategoryService;
import com.bs.exp4.util.ConstantUtil;
import com.bs.exp4.util.StrUtil;
import com.bs.exp4.vo.PageBean;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    @Override
    public PageBean<Category> queryCategoryList(String categoryName, int currentPage, int pageCount, String orderBy) {
        if (currentPage <= 0){
            currentPage = ConstantUtil.DEFAULT_PAGE;
        }
        if (pageCount <= 0) {
            pageCount = ConstantUtil.DEFAULT_PAGE_COUNT;
        }

        return categoryDao.queryCategoryList(categoryName,currentPage,pageCount,orderBy);
    }

    @Override
    public boolean addCategory(String categoryName) {
        if (StrUtil.isBlank(categoryName)){
            return false;
        }
        return categoryDao.addCategory(categoryName);
    }

    @Override
    public Category queryCategoryById(int id) {
        if (id==0){
            throw new RuntimeException("根据id查询分类失败。为啥");
        }
        return categoryDao.queryCategoryById(id);
    }

    @Override
    public boolean updateCateogry(int categoryId, String categoryName) {
        if (categoryId == 0)
            return false;
        if (StrUtil.isBlank(categoryName))
            return false;
        return categoryDao.updateCategory(categoryId,categoryName);
    }

    @Override
    public boolean deleteCategoryById(int categoryId) {
        if (categoryId <= 1){
            return false;
        }
        return categoryDao.deleteCategoryById(categoryId);
    }

    @Override
    public boolean deleteCategoriesBatch(int[] categoryIds) {
        if (categoryIds==null || categoryIds.length==0){
            return false;
        }
        return categoryDao.deleteCategoriesBatch(categoryIds);
    }
}
