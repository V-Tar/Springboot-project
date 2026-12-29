package com.example.demo.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class DishForm {

    @NotBlank(message = "Name cannot be empty")
    private String name;
    private String description;
    @NotNull(message = "Price cannot be empty")
    @Positive(message = "Price must be positive")
    private Integer price;
    @NotBlank(message = "Category cannot be empty")
    private String category;

    public void setName(String name) {
        this.name = name;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setPrice(Integer price) {
        this.price = price;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public Integer getPrice() {
        return price;
    }
    public String getCategory() {
        return category;
    }
}
