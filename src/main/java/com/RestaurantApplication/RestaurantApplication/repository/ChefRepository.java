package com.RestaurantApplication.RestaurantApplication.repository;

import com.RestaurantApplication.RestaurantApplication.model.Chef;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChefRepository extends JpaRepository<Chef, Long> {
}
