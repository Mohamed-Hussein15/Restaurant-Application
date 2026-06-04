package com.RestaurantApplication.RestaurantApplication.Service;

import com.RestaurantApplication.RestaurantApplication.model.Chef;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ChefService {

    List<Chef> findAll();

}
