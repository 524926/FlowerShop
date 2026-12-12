package com.bs.exp4.service;

import com.bs.exp4.entity.Category;
import com.bs.exp4.vo.PageBean;

import java.util.List;
import java.util.Map;

public interface CategoryService {

    List<Category> queryAllCategories();

    PageBean<Category> queryCategoryList(String categoryName, int currentPage, int defaultPageCount, String orderBy);

    boolean addCategory(String categoryName);

    Category queryCategoryById(int id);

    boolean updateCateogry(int categoryId, String categoryName);

    boolean deleteCategoryById(int categoryId);

    boolean deleteCategoriesBatch(int[] categoryIds);
}
