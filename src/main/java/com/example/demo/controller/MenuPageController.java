package com.example.demo.controller;
import com.example.demo.model.RestaurantTable;
import com.example.demo.model.Dish;
import com.example.demo.service.TableService;
import org.springframework.ui.Model;
import com.example.demo.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class MenuPageController {
    private final DishService dishService;
    private final TableService tableService;

    public MenuPageController(DishService dishService, TableService tableService) {
        this.dishService = dishService;
        this.tableService = tableService;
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
    @GetMapping("/tables/{id}/menu")
    public String tableById(Model model, @PathVariable int id) {
        RestaurantTable table = tableService.getTableById(id);
        if (table == null) {
            return "redirect:/";
        }
        model.addAttribute("table", table);
        model.addAttribute("dishes", dishService.getAllDishes());
        model.addAttribute("title", "Our Menu");
        return "menu";
    }
    @GetMapping("/tables/{id}/menu/{dishId}")
    public String tableByIdAndDishId(Model model, @PathVariable int id, @PathVariable int dishId) {
        RestaurantTable table = tableService.getTableById(id);
        if (table == null) {
            return "redirect:/";
        }
        Dish dish = dishService.getDishById(dishId);
        if (dish == null) {
            return "redirect:/tables/" + id + "/menu";
        }
        model.addAttribute("table", table);
        model.addAttribute("dish", dish);
        return "menu-item";
    }
}
