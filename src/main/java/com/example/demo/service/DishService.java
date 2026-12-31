package com.example.demo.service;

import com.example.demo.form.DishForm;
import com.example.demo.model.Dish;
import com.example.demo.repository.DishRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DishService {
    private final DishRepository dishRepository;
    public DishService(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }
    public List<Dish> getAllDishes() {
        return dishRepository.findAll();
    }
    public Dish getDishById(int id) {
        return dishRepository.findById(id).orElse(null);
    }
    public Dish saveDish(DishForm form) {
        return dishRepository.save(new Dish(form.getName(), form.getDescription(), form.getPrice(), form.getCategory()));
    }
    public Dish updateDish(int id, DishForm form) {
        Dish dish = getDishById(id);
        if (dish == null) {
            return null;
        }
        dish.update(form.getName(), form.getDescription(), form.getPrice(), form.getCategory());
        return dishRepository.save(dish);
    }

}