package com.example.nutriguide.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nutriguide.R;

public class UserDetailsActivity extends AppCompatActivity {

    EditText etHeight, etWeight;
    Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_details);

        etHeight = findViewById(R.id.etHeight);
        etWeight = findViewById(R.id.etWeight);
        btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String heightStr = etHeight.getText().toString();
                String weightStr = etWeight.getText().toString();

                if (heightStr.length() == 0 || weightStr.length() == 0) {
                    Toast.makeText(UserDetailsActivity.this,
                            "Please enter height and weight",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                double height;
                double weight;

                try {
                    height = Double.valueOf(heightStr);
                    weight = Double.valueOf(weightStr);
                } catch (NumberFormatException e) {
                    Toast.makeText(UserDetailsActivity.this,
                            "Invalid number format",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                if (height < 50 || weight < 10) {
                    Toast.makeText(UserDetailsActivity.this,
                            "Enter realistic values",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent intent = new Intent(UserDetailsActivity.this, BMIActivity.class);
                intent.putExtra("height", height);
                intent.putExtra("weight", weight);
                startActivity(intent);
            }
        });
    }
}
