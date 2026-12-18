package com.fashionstore.dao;

import com.fashionstore.model.Category;

import java.util.List;

public interface CategoryDAO {

    boolean saveCategory(Category category);

    Category getCategoryById(int categoryId);

    Category getCategoryByName(String categoryName);

    List<Category> getAllCategories();

    boolean updateCategory(Category category);

    boolean deleteCategory(int categoryId);

    boolean existsByName(String categoryName);
}