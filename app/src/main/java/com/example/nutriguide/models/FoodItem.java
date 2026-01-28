package com.example.nutriguide.models;

public class FoodItem {

    String name;
    String calories;

    public FoodItem(String name, String calories) {
        this.name = name;
        this.calories = calories;
    }

    public String getName() {
        return name;
    }

    public String getCalories() {
        return calories;
    }
}

