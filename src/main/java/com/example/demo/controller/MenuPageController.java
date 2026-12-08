package com.example.demo.controller;

import com.example.demo.model.Dish;
import org.springframework.ui.Model;
import com.example.demo.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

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

    @GetMapping("/menu/{id}")
    public String menuById(Model model, @PathVariable int id) {
        Dish dish = dishService.getDishById(id);
        if (dish != null) {
            model.addAttribute("dish", dish);
            return "menu-item";
        }
        return "redirect:/menu";
    }
}
