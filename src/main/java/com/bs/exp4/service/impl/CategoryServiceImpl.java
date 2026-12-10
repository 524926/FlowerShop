package com.bs.exp4.service.impl;

import com.bs.exp4.service.CategoryService;

public class CategoryServiceImpl implements CategoryService {
    private final CategoryService categoryService;

    public CategoryServiceImpl(CategoryService categoryService) {
        this.categoryService = categoryService;
    }
}
