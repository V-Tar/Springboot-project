package com.example.demo.controller;

import com.example.demo.service.TableService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller

public class HomeController {

    private final TableService tableService;

    public HomeController(TableService tableService) {
        this.tableService = tableService;
    }

    @GetMapping(value = "/")
    public String home(Model model) {
        model.addAttribute("tables", tableService.getAllTables());
        return "index";
    }
}
