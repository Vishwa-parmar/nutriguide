package com.example.nutriguide.activities;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nutriguide.R;
import com.example.nutriguide.models.FoodAdapter;
import com.example.nutriguide.models.FoodItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FoodListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Button btnRefreshMenu;
    String category;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_list);

        recyclerView = findViewById(R.id.recyclerFood);
        btnRefreshMenu = findViewById(R.id.btnRefreshMenu);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        category = getIntent().getStringExtra("category");

        // First time load
        recyclerView.setAdapter(new FoodAdapter(generateMenu(category)));

        // Refresh menu button
        btnRefreshMenu.setOnClickListener(v -> {
            recyclerView.setAdapter(new FoodAdapter(generateMenu(category)));
        });
    }

    // ================= MENU GENERATOR =================
    private List<FoodItem> generateMenu(String category) {

        List<FoodItem> foodList = new ArrayList<>();
        Random random = new Random();
        int choice = random.nextInt(3);

        // ================= UNDERWEIGHT =================
        if (category.equals("Underweight")) {

            if (choice == 0) {
                foodList.add(new FoodItem("🍳 Breakfast", "Poha (250 kcal), Paratha (300 kcal), Milk (150 kcal)"));
                foodList.add(new FoodItem("🍛 Lunch", "Rice (300 kcal), Dal (200 kcal), Green Veg Sabzi (150 kcal), Salad"));
                foodList.add(new FoodItem("☕ Snacks", "Banana (100 kcal), Nuts (180 kcal), Fruit Juice (120 kcal)"));
                foodList.add(new FoodItem("🌙 Dinner", "Khichdi (350 kcal), Boiled Sprouts (200 kcal)"));
            } else if (choice == 1) {
                foodList.add(new FoodItem("🍳 Breakfast", "Oats with Milk (280 kcal), Peanut Butter Toast (250 kcal)"));
                foodList.add(new FoodItem("🍛 Lunch", "Chapati (2) (240 kcal), Paneer Sabzi (350 kcal), Salad"));
                foodList.add(new FoodItem("☕ Snacks", "Dry Fruits (200 kcal), Smoothie (180 kcal)"));
                foodList.add(new FoodItem("🌙 Dinner", "Veg Pulao (400 kcal), Curd (150 kcal)"));
            } else {
                foodList.add(new FoodItem("🍳 Breakfast", "Upma (300 kcal), Boiled Eggs / Sprouts (200 kcal)"));
                foodList.add(new FoodItem("🍛 Lunch", "Rajma Rice (450 kcal), Veg Sabzi"));
                foodList.add(new FoodItem("☕ Snacks", "Fruit Bowl (180 kcal), Nuts (150 kcal)"));
                foodList.add(new FoodItem("🌙 Dinner", "Chapati (2) + Dal (300 kcal)"));
            }
        }

        // ================= NORMAL =================
        else if (category.equals("Normal")) {

            if (choice == 0) {
                foodList.add(new FoodItem("🍳 Breakfast", "Poha (220 kcal), Fruits (100 kcal)"));
                foodList.add(new FoodItem("🍛 Lunch", "Dal (180 kcal), Chapati (2) (240 kcal), Veg Sabzi, Salad"));
                foodList.add(new FoodItem("☕ Snacks", "Roasted Chana (150 kcal), Juice (100 kcal)"));
                foodList.add(new FoodItem("🌙 Dinner", "Khichdi (300 kcal), Curd (100 kcal)"));
            } else if (choice == 1) {
                foodList.add(new FoodItem("🍳 Breakfast", "Oats (250 kcal), Apple (80 kcal)"));
                foodList.add(new FoodItem("🍛 Lunch", "Rice (250 kcal), Dal (180 kcal), Green Veg Sabzi"));
                foodList.add(new FoodItem("☕ Snacks", "Fruit Bowl (150 kcal), Nuts (100 kcal)"));
                foodList.add(new FoodItem("🌙 Dinner", "Chapati (2) + Veg Curry (280 kcal)"));
            } else {
                foodList.add(new FoodItem("🍳 Breakfast", "Smoothie (200 kcal), Toast (120 kcal)"));
                foodList.add(new FoodItem("🍛 Lunch", "Balanced Thali (450 kcal)"));
                foodList.add(new FoodItem("☕ Snacks", "Sprouts Salad (150 kcal)"));
                foodList.add(new FoodItem("🌙 Dinner", "Soup (120 kcal), Light Veg Meal (200 kcal)"));
            }
        }

        // ================= OVERWEIGHT / OBESE =================
        else {

            if (choice == 0) {
                foodList.add(new FoodItem("🍳 Breakfast", "Fruits (120 kcal), Green Tea"));
                foodList.add(new FoodItem("🍛 Lunch", "Dal (150 kcal), Salad, Steamed Veg Sabzi"));
                foodList.add(new FoodItem("☕ Snacks", "Apple (80 kcal), Nuts (50 kcal)"));
                foodList.add(new FoodItem("🌙 Dinner", "Vegetable Soup (150 kcal), Boiled Sprouts"));
            } else if (choice == 1) {
                foodList.add(new FoodItem("🍳 Breakfast", "Oats (200 kcal), Fruit"));
                foodList.add(new FoodItem("🍛 Lunch", "Chapati (1) (120 kcal), Veg Sabzi, Salad"));
                foodList.add(new FoodItem("☕ Snacks", "Buttermilk (50 kcal), Roasted Chana"));
                foodList.add(new FoodItem("🌙 Dinner", "Khichdi (220 kcal)"));
            } else {
                foodList.add(new FoodItem("🍳 Breakfast", "Smoothie (180 kcal)"));
                foodList.add(new FoodItem("🍛 Lunch", "Brown Rice (200 kcal), Dal (150 kcal), Veg Sabzi"));
                foodList.add(new FoodItem("☕ Snacks", "Fruit Bowl (120 kcal)"));
                foodList.add(new FoodItem("🌙 Dinner", "Soup + Salad (180 kcal)"));
            }
        }

        return foodList;
    }
}
