package com.example.nutriguide.utils;

public class BMICalculator {

    public static double calculateBMI(double weightKg, double heightCm) {
        double heightMeter = heightCm / 100;
        return weightKg / (heightMeter * heightMeter);
    }

    public static String getBMICategory(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }
}
