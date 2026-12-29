package com.example.demo.form;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class DishForm {

    @NotBlank(message = "Name cannot be empty")
    @Size(max = 50, message = "Name cannot be more than 50 characters")
    private String name;

    @Size(max = 200, message = "Description cannot be more than 200 characters")
    private String description;

    @NotNull(message = "Price cannot be empty")
    @Positive(message = "Price must be positive")
    @Max(value = 10000, message = "Price cannot be more than 10000")
    private BigDecimal price;

    @NotBlank(message = "Category cannot be empty")
    @Size(max = 30, message = "Category cannot be more than 30 characters")
    private String category;

    public void setName(String name) {
        this.name = name;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setPrice(BigDecimal price) {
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
    public BigDecimal getPrice() {
        return price;
    }
    public String getCategory() {
        return category;
    }
}
