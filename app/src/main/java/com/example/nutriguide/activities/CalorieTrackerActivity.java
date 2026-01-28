package com.example.nutriguide.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nutriguide.R;

import java.util.HashMap;

public class CalorieTrackerActivity extends AppCompatActivity {

    Spinner spinnerFood;
    EditText etQuantity;
    TextView tvResult, tvRemaining, tvHistory;
    Button btnAdd;

    int consumedCalories = 0;
    double dailyLimit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calorie_tracker);

        spinnerFood = findViewById(R.id.spinnerFood);
        etQuantity = findViewById(R.id.etQuantity);
        tvResult = findViewById(R.id.tvResult);
        tvRemaining = findViewById(R.id.tvRemaining);
        btnAdd = findViewById(R.id.btnAdd);
        tvHistory = findViewById(R.id.tvHistory);


        dailyLimit = getIntent().getDoubleExtra("dailyCalories", 0);

        String[] foods = {
                "Poha", "Rice", "Dal", "Roti", "Fruits", "Juice", "Nuts"
        };

        HashMap<String, Integer> calorieMap = new HashMap<>();
        calorieMap.put("Poha", 220);
        calorieMap.put("Rice", 200);
        calorieMap.put("Dal", 180);
        calorieMap.put("Roti", 120);
        calorieMap.put("Fruits", 100);
        calorieMap.put("Juice", 100);
        calorieMap.put("Nuts", 150);

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, R.layout.spinner_item_black, foods);
        adapter.setDropDownViewResource(R.layout.spinner_item_black);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFood.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {

            String qtyStr = etQuantity.getText().toString().trim();

            if (qtyStr.isEmpty()) {
                Toast.makeText(this, "Enter quantity", Toast.LENGTH_SHORT).show();
                return;
            }

            int quantity = Integer.parseInt(qtyStr);
            String selectedFood = spinnerFood.getSelectedItem().toString();

            int calories = calorieMap.get(selectedFood) * quantity;
            consumedCalories += calories;

            tvResult.setText("Calories Consumed: " + consumedCalories + " kcal");

            double remaining = dailyLimit - consumedCalories;
            tvRemaining.setText(
                    "Remaining Calories: " + String.format("%.0f", remaining) + " kcal"
            );
            tvHistory.append(
                    "\n" + selectedFood + " × " + quantity + " = " + calories + " kcal"
            );
        });
    }
}
