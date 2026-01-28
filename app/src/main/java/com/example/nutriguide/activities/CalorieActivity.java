package com.example.nutriguide.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nutriguide.R;
import com.example.nutriguide.utils.CalorieCalculator;

public class CalorieActivity extends AppCompatActivity {

    TextView tvCalories;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calorie);

        tvCalories = findViewById(R.id.tvCalories);

        double weight = getIntent().getDoubleExtra("weight", 0);

        double calories = CalorieCalculator.calculateCalories(weight);

        tvCalories.setText("Daily Calories: " + String.format("%.0f", calories));
    }
}
