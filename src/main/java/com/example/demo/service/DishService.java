package com.example.demo.service;

import com.example.demo.model.Dish;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DishService {
    private final List<Dish> dishes = List.of(
            new Dish("Pizza", "Delicious pizza", 150, "Main"),
            new Dish("Burger", "Meaty Burger", 120, "Main"),
            new Dish("Ice Cream", "Vanilla ice cream", 30, "Dessert")
    );

    public List<Dish> getAllDishes() {
        return dishes;
    }
}

