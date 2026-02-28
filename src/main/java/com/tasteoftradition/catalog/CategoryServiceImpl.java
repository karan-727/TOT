package com.tasteoftradition.catalog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    CategoryRepository categoryRepository;

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(Objects.requireNonNull(id))
                .orElseThrow(() -> new RuntimeException("Error: Category not found."));
    }

    @Override
    public Category createCategory(CategoryRequest categoryRequest) {
        if (categoryRepository.findByName(categoryRequest.getName()).isPresent()) {
            throw new RuntimeException("Error: Category already exists!");
        }
        Category category = new Category();
        category.setName(categoryRequest.getName());
        category.setType(categoryRequest.getType());
        return categoryRepository.save(category);
    }

    @Override
    public Category updateCategory(Long id, CategoryRequest categoryRequest) {
        Category category = getCategoryById(id);

        if (!category.getName().equals(categoryRequest.getName()) &&
                categoryRepository.findByName(categoryRequest.getName()).isPresent()) {
            throw new RuntimeException("Error: Category name already exists!");
        }

        category.setName(categoryRequest.getName());
        category.setType(categoryRequest.getType());
        return categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = getCategoryById(id);
        if (category != null) {
            categoryRepository.delete(category);
        }
    }
}
