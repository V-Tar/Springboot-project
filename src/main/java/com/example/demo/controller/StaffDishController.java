package com.example.demo.controller;

import com.example.demo.form.DishForm;
import com.example.demo.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/staff/menu")
public class StaffDishController {

    private final DishService dishService;
    public StaffDishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping("/new")
    public String newDish(Model model) {
        model.addAttribute("dishForm", new DishForm());
        return "staff/dish-form";
    }
}
