package com.example.demo.controller;

import com.example.demo.model.Dish;
import com.example.demo.service.DishService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DishApiController {

    private final DishService dishService;
    public DishApiController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping("/api/dishes")
    public List<Dish> getAllDishes() {
        return dishService.getAllDishes();
    }
}
