package com.example.demo.controller;

import com.example.demo.form.DishForm;
import com.example.demo.model.Dish;
import com.example.demo.service.DishService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/staff/menu")
public class StaffDishController {

    private final DishService dishService;

    public StaffDishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping
    public String dishes(Model model) {
        model.addAttribute("dishes", dishService.getAllDishes());
        return "staff/dish-list";
    }

    @GetMapping("/new")
    public String newDish(Model model) {
        model.addAttribute("dishForm", new DishForm());
        return "staff/dish-form";
    }

    @GetMapping("/{id}/edit")
    public String editDish(Model model, @PathVariable int id) {
        Dish dish = dishService.getDishById(id);
        if (dish == null) {
            return "redirect:/staff/menu";
        }

        DishForm form = new DishForm();
        form.setName(dish.getName());
        form.setDescription(dish.getDescription());
        form.setPrice(dish.getPrice());
        form.setCategory(dish.getCategory());

        model.addAttribute("dishForm", form);
        model.addAttribute("dishId", id);

        return "staff/dish-edit";
    }
    @PostMapping("/{id}")
    public String updateDish(@PathVariable int id, @Valid @ModelAttribute("dishForm") DishForm form, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("dishId", id);
            return "staff/dish-edit";
        }
        dishService.updateDish(id, form);
        return "redirect:/staff/menu";
    }

    @PostMapping
    public String saveDish(@Valid @ModelAttribute("dishForm") DishForm form, BindingResult result) {
        if (result.hasErrors()) {
            return "staff/dish-form";
        }
        dishService.saveDish(form);
        return "redirect:/staff/menu";
    }
}
