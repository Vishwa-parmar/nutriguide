package com.example.nutriguide.activities;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nutriguide.R;
import com.example.nutriguide.utils.BMICalculator;

public class BMIActivity extends AppCompatActivity {

    TextView tvBMIValue, tvBMICategory, tvCalories, tvDiet;
    Button btnFoodList, btnTrackIntake;

    String category;
    double dailyCalories;   // ✅ CLASS-LEVEL VARIABLE (IMPORTANT)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bmi);

        // ---------- INIT VIEWS ----------
        tvBMIValue = findViewById(R.id.tvBMIValue);
        tvBMICategory = findViewById(R.id.tvBMICategory);
        tvCalories = findViewById(R.id.tvCalories);
        tvDiet = findViewById(R.id.tvDiet);

        btnFoodList = findViewById(R.id.btnFoodList);
        btnTrackIntake = findViewById(R.id.btnTrackIntake);

        // ---------- GET DATA ----------
        double height = getIntent().getDoubleExtra("height", 0);
        double weight = getIntent().getDoubleExtra("weight", 0);

        if (height == 0 || weight == 0) {
            Toast.makeText(this, "Invalid data received", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // ---------- BMI & CALORIES ----------
        double bmi = BMICalculator.calculateBMI(weight, height);
        category = BMICalculator.getBMICategory(bmi);

        double activityFactor = 1.6; // default moderate
        dailyCalories = weight * 24 * activityFactor;   // ✅ NO "double" HERE

        // ---------- DIET SUMMARY (2-LINER ONLY) ----------
        String dietSummary;

        if (category.equals("Underweight")) {
            dietSummary =
                    "Diet Focus:\n" +
                            "High-calorie, protein-rich foods\n" +
                            "to support healthy weight gain.";
        } else if (category.equals("Normal")) {
            dietSummary =
                    "Diet Focus:\n" +
                            "Balanced diet with fruits,\n" +
                            "vegetables and whole grains.";
        } else {
            dietSummary =
                    "Diet Focus:\n" +
                            "Low-fat, high-fiber meals\n" +
                            "to support healthy weight loss.";
        }

        // ---------- SET TEXT ----------
        tvBMIValue.setText("BMI: " + String.format("%.2f", bmi));
        tvBMICategory.setText("Category: " + category);
        tvCalories.setText("Daily Calories: " + String.format("%.0f", dailyCalories) + " kcal");
        tvDiet.setText(dietSummary);

        // ---------- VIEW FOOD LIST ----------
        btnFoodList.setOnClickListener(v -> {
            Intent intent = new Intent(BMIActivity.this, FoodListActivity.class);
            intent.putExtra("category", category);
            startActivity(intent);
        });

        // ---------- TRACK INTAKE (NULL SAFE) ----------
        if (btnTrackIntake != null) {
            btnTrackIntake.setOnClickListener(v -> {
                Intent intent = new Intent(BMIActivity.this, CalorieTrackerActivity.class);
                intent.putExtra("dailyCalories", dailyCalories);
                startActivity(intent);
            });
        }
    }
}
