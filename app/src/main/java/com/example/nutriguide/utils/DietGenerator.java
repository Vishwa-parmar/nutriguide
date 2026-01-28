package com.example.nutriguide.utils;

import java.util.Random;

public class DietGenerator {

    public static String getDietPlan(String category) {

        Random random = new Random();
        int choice = random.nextInt(3); // 0,1,2

        if (category.equals("Underweight")) {

            String[] plans = {
                    "Breakfast: Banana shake + nuts\nLunch: Rice, dal, paneer\nDinner: Chapati, vegetables",
                    "Breakfast: Oats with milk\nLunch: Veg pulao + curd\nDinner: Paneer curry with roti",
                    "Breakfast: Peanut butter toast\nLunch: Rajma rice\nDinner: Mixed veg + chapati"
            };

            return plans[choice];

        } else if (category.equals("Normal")) {

            String[] plans = {
                    "Breakfast: Fruits + oats\nLunch: Dal, roti, sabzi\nDinner: Light veg meal",
                    "Breakfast: Boiled eggs / sprouts\nLunch: Rice, curd, vegetables\nDinner: Soup + salad",
                    "Breakfast: Smoothie\nLunch: Balanced thali\nDinner: Chapati + veg curry"
            };

            return plans[choice];

        } else { // Overweight / Obese

            String[] plans = {
                    "Breakfast: Fruits\nLunch: Salad + dal\nDinner: Soup",
                    "Breakfast: Green tea + sprouts\nLunch: Veg curry + roti\nDinner: Steamed vegetables",
                    "Breakfast: Apple\nLunch: Brown rice + dal\nDinner: Salad"
            };

            return plans[choice];
        }
    }
}
