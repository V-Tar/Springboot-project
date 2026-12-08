package com.example.demo.model;

public class RestaurantTable {

    private int id;
    private int tableNumber;

    public RestaurantTable(int id, int tableNumber) {
        this.id = id;
        this.tableNumber = tableNumber;
    }

    public int getId() {
        return id;
    }

    public int getTableNumber() {
        return tableNumber;
    }
}
