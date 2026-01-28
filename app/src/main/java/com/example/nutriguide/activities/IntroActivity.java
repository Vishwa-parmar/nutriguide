package com.example.nutriguide.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nutriguide.R;

public class IntroActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro);

        Button btnStart = findViewById(R.id.btnStartBMI);
        btnStart.setOnClickListener(v -> {
            Intent intent = new Intent(IntroActivity.this, UserDetailsActivity.class);
            startActivity(intent);
        });
    }
}
