package com.example.demo.service;

import com.example.demo.model.Dish;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DishService {
    private final List<Dish> dishes = List.of(
            new Dish(1, "Pizza", "Delicious pizza", 150, "Main"),
            new Dish(2, "Burger", "Meaty Burger", 120, "Main"),
            new Dish(3, "Ice Cream", "Vanilla ice cream", 30, "Dessert")
    );

    public List<Dish> getAllDishes() {
        return dishes;
    }

    public Dish getDishById(int id) {
        return dishes.stream().filter(dish -> dish.getId() == id).findFirst().orElse(null);
    }
}

