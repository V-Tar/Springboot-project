package com.example.demo.service;

import com.example.demo.model.RestaurantTable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TableService {
    private final List<RestaurantTable> tables = List.of(
            new RestaurantTable(1, 1),
            new RestaurantTable(2, 2),
            new RestaurantTable(3, 3),
            new RestaurantTable(4, 4),
            new RestaurantTable(5, 5)
    );

    public List<RestaurantTable> getAllTables() {
        return tables;
    }

    public RestaurantTable getTableById(int id) {
        return tables.stream().filter(table -> table.getId() == id).findFirst().orElse(null);
    }
}
