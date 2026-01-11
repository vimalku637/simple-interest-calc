package com.vk.simpleinterest;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etPrinciple = findViewById(R.id.etPrinciple);
        EditText etRate = findViewById(R.id.etRate);
        EditText etTime = findViewById(R.id.etTime);
        Button btnCalculate = findViewById(R.id.btnCalculate);
        TextView tvResult = findViewById(R.id.tvResult);

        btnCalculate.setOnClickListener(v -> {
            calculateInterest(etPrinciple, etRate, etTime, tvResult);
        });
    }

    private void calculateInterest(EditText etPrinciple, EditText etRate, EditText etTime, TextView tvResult) {
        try {
            double principle = Double.parseDouble(etPrinciple.getText().toString());
            double rate = Double.parseDouble(etRate.getText().toString());
            double time = Double.parseDouble(etTime.getText().toString());

            if (etPrinciple.getText().toString().isEmpty() ||
                    etRate.getText().toString().isEmpty() ||
                    etTime.getText().toString().isEmpty()) {
                tvResult.setText("Please enter all fields with valid values");
                return;
            }

            // Calculate simple interest (SI = (P * R * T) / 100)
            double interest = (principle * rate * time) / 100;
            tvResult.setText("Simple Interest: " + interest);
        } catch (NumberFormatException e) {
            tvResult.setText("Invalid input");
        }
    }
}