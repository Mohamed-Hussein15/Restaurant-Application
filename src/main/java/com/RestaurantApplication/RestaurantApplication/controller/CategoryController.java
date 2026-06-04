package com.RestaurantApplication.RestaurantApplication.controller;

import com.RestaurantApplication.RestaurantApplication.Service.CategoryService;
import com.RestaurantApplication.RestaurantApplication.exceptions.NotFoundException;
import com.RestaurantApplication.RestaurantApplication.model.Category;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<List<Category>> getAll() {
        return ResponseEntity.ok(categoryService.findAll());
    }

    @PostMapping
    public ResponseEntity<Category> create(@RequestBody Category category) {
        Category savedCategory = categoryService.saveCategory(category);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest().path("/{id}")
                .buildAndExpand(savedCategory.getId())
                .toUri();
        return ResponseEntity.created(location)
                .body(savedCategory);
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<Category>> bulkCreate(@RequestBody List<Category> categories) {
        return ResponseEntity.ok(categoryService.saveCategories(categories));
    }

    @PutMapping
    public ResponseEntity<Category> update(@RequestBody Category category) {
        return ResponseEntity.ok(categoryService.updateCategory(category));
    }

    @PutMapping("/bulk")
    public ResponseEntity<List<Category>> updateBulk(@RequestBody List<Category> categories) {
        return ResponseEntity.ok(categoryService.updateCategories(categories));
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestParam Long id) {
        categoryService.deleteCategoryById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/bulk")
    public ResponseEntity<Void> deleteBulk(@RequestParam List<Long> ids) {
        categoryService.deleteCategoriesById(ids);
        return ResponseEntity.noContent().build();
    }

}
