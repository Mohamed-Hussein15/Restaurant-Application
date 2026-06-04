package com.RestaurantApplication.RestaurantApplication.Service.impl;

import com.RestaurantApplication.RestaurantApplication.Service.ChefService;
import com.RestaurantApplication.RestaurantApplication.model.Chef;
import com.RestaurantApplication.RestaurantApplication.repository.ChefRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChefServiceImpl implements ChefService {

    private ChefRepository chefRepository;

    public ChefServiceImpl(ChefRepository chefRepository) {
        this.chefRepository = chefRepository;
    }

    @Override
    public List<Chef> findAll() {
        return chefRepository.findAll();
    }
}
