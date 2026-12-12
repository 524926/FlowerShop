package com.bs.exp4.dao;

import com.bs.exp4.entity.Category;
import com.bs.exp4.vo.PageBean;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface CategoryDao {
    List<Category> queryAllCategoris();

    PageBean<Category> queryCategoryList(String categoryName, int currentPage, int pageCount, String orderBy);

    boolean addCategory(String categoryName);

    Category queryCategoryById(int id);

    boolean updateCategory(int categoryId, String categoryName);

    boolean deleteCategoryById(int categoryId);

    boolean deleteCategoriesBatch(int[] categoryIds);
}
