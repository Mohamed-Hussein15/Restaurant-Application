package com.RestaurantApplication.RestaurantApplication.Service.impl;

import com.RestaurantApplication.RestaurantApplication.Service.CategoryService;
import com.RestaurantApplication.RestaurantApplication.exceptions.DuplicateRecordException;
import com.RestaurantApplication.RestaurantApplication.model.Category;
import com.RestaurantApplication.RestaurantApplication.exceptions.EmptyValueException;
import com.RestaurantApplication.RestaurantApplication.exceptions.NotFoundException;
import com.RestaurantApplication.RestaurantApplication.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Category findById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    @Override
    public List<Category> findByName(String name) {
        return categoryRepository.findCategoriesByName(name);
    }

    @Override
    public Category saveCategory(Category category) {
        if (category.getName() == null || category.getName().isEmpty()) {
            throw new EmptyValueException("Category name must not be empty");
        }
        if (categoryRepository.existsByName(category.getName())) {
            throw new DuplicateRecordException("Category with name " + category.getName() + " already exists");
        }
        return categoryRepository.save(category);
    }

    @Override
    public void deleteCategoryById(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new NotFoundException("Category with id " + id + " not found");
        }
        categoryRepository.deleteById(id);
    }

    @Override
    public void deleteByName(String name) {
        if (!categoryRepository.existsByName(name)) {
            throw new NotFoundException("Category with name " + name + " not found");
        }
        categoryRepository.deleteByName(name);
    }

    @Override
    public void deleteCategoriesById(List<Long> ids) {
        List<Category> categories = categoryRepository.findAllById(ids);
        if (categories.isEmpty()) {
            throw new NotFoundException("No categories found for ids: " + ids);
        }
        categoryRepository.deleteAll(categories);
    }

    @Override
    public Category updateCategory(Category category) {
        if(category.getId() == null) {
            throw new EmptyValueException("Category id must not be empty");
        }
        Category updatedCategory = categoryRepository.findById(category.getId()).
                orElseThrow(() ->
                        new NotFoundException("Category with ID " + category.getId() + " not found"
                        ));

        Category existingCategory =
                categoryRepository.findCategoryByName(category.getName());

        if (existingCategory != null &&
                !existingCategory.getId().equals(category.getId())) {

            throw new DuplicateRecordException(
                    "Category with name " + category.getName() + " already exists"
            );
        }
        updatedCategory.setName(category.getName());
        updatedCategory.setLogo(category.getLogo());
        updatedCategory.setFlag(category.getFlag());
        return categoryRepository.save(updatedCategory);
    }

    @Override
    public List<Category> saveCategories(List<Category> categories) {
        for (Category category : categories) {
            if (category.getName() == null || category.getName().isEmpty()) {
                throw new EmptyValueException("Category name must not be empty");
            }
            if (categoryRepository.existsByName(category.getName())) {
                throw new DuplicateRecordException("Category with name " + category.getName() + " already exists");
            }
        }
        return categoryRepository.saveAll(categories);
    }

    @Override
    public List<Category> updateCategories(List<Category> categories) {

        for (Category category : categories) {

            if (category.getId() == null) {
                throw new EmptyValueException("Category id must not be empty");
            }

            Category existingById = categoryRepository.findById(category.getId())
                    .orElseThrow(() ->
                            new NotFoundException(
                                    "Category with ID " + category.getId() + " not found"
                            ));

            Category existingByName =
                    categoryRepository.findCategoryByName(category.getName());

            if (existingByName != null &&
                    !existingByName.getId().equals(category.getId())) {

                throw new DuplicateRecordException(
                        "Category with name " + category.getName() + " already exists"
                );
            }

            existingById.setName(category.getName());
            existingById.setLogo(category.getLogo());
            existingById.setFlag(category.getFlag());
        }

        return categoryRepository.saveAll(categories);
    }
}
