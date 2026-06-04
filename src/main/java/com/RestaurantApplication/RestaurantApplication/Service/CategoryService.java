package com.RestaurantApplication.RestaurantApplication.Service;

import com.RestaurantApplication.RestaurantApplication.model.Category;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CategoryService {

    public List<Category> findAll();

    public Category findById(Long id);

    public List<Category> findByName(String name);

    public Category saveCategory(Category category);

    public void deleteCategoryById(Long id);

    public void deleteByName(String name);

    public void deleteCategoriesById(List<Long> ids);

    public Category updateCategory(Category category);

    public List<Category> saveCategories(List<Category> categories);

    public List<Category> updateCategories(List<Category> categories);
}
