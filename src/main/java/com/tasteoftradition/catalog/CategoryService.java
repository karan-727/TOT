package com.tasteoftradition.catalog;

import java.util.List;

public interface CategoryService {
    List<Category> getAllCategories();
    Category getCategoryById(Long id);
    Category createCategory(CategoryRequest categoryRequest);
    Category updateCategory(Long id, CategoryRequest categoryRequest);
    void deleteCategory(Long id);
}
