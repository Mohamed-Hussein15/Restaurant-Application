package com.RestaurantApplication.RestaurantApplication.controller;

import com.RestaurantApplication.RestaurantApplication.Service.impl.ChefServiceImpl;
import com.RestaurantApplication.RestaurantApplication.model.Chef;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/chef")
public class ChefController {
    private ChefServiceImpl chefService;

    @Autowired
    public void setChefService(ChefServiceImpl chefService) {
        this.chefService = chefService;
    }

    @GetMapping
    public ResponseEntity<List<Chef>> findAll() {
        return ResponseEntity.ok().body(chefService.findAll());
    }
}
