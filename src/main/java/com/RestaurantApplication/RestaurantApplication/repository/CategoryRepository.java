package com.RestaurantApplication.RestaurantApplication.repository;

import com.RestaurantApplication.RestaurantApplication.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findCategoriesByName(String name);

    boolean existsByName(String name);

    void deleteByName(String name);

    Category findCategoryByName(String name);

}
