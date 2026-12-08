package com.example.demo.controller;
import java.util.List;
import com.example.demo.model.RestaurantTable;

import com.example.demo.service.TableService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TableApiController {

    private final TableService tableService;
    public TableApiController(TableService tableService) {
        this.tableService = tableService;
    }
    @GetMapping("/api/tables")
    public List <RestaurantTable> getAllTables() {
        return tableService.getAllTables();
    }
}
