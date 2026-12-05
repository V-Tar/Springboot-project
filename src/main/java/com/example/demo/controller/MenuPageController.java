package com.example.demo.controller;

import org.springframework.ui.Model;
import com.example.demo.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MenuPageController {
    private final DishService dishService;
    public MenuPageController(DishService dishService) {
        this.dishService = dishService;
    }
    @GetMapping("/menu")
    public String menu(Model model) {
        model.addAttribute("dishes", dishService.getAllDishes());
        model.addAttribute("title", "Our Menu");
        return "menu";
    }
}
