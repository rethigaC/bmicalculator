
package com.example.bmicalculator;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etHeight;
    Spinner spinnerWeight;
    Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etHeight = findViewById(R.id.etHeight);
        spinnerWeight = findViewById(R.id.spinnerWeight);
        btnCalculate = findViewById(R.id.btnCalculate);

        // Weight values for Spinner (40kg to 120kg)
        String[] weights = new String[81];
        int index = 0;
        for (int i = 40; i <= 120; i++) {
            weights[index] = i + " kg";
            index++;
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                weights
        );

        spinnerWeight.setAdapter(adapter);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String heightText = etHeight.getText().toString();

                if (heightText.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter height", Toast.LENGTH_SHORT).show();
                    return;
                }

                float height = Float.parseFloat(heightText);

                String selectedWeight = spinnerWeight.getSelectedItem().toString();
                int weight = Integer.parseInt(selectedWeight.replace(" kg", ""));

                // BMI Formula: weight / (height * height)
                float bmi = weight / (height * height);

                if (bmi >= 18.5 && bmi <= 24.9) {
                    Toast.makeText(MainActivity.this,
                            "Normal BMI: " + String.format("%.2f", bmi),
                            Toast.LENGTH_LONG).show();
                } else {
                    AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                    builder.setTitle("Abnormal BMI");
                    builder.setMessage("Your BMI is: " + String.format("%.2f", bmi)
                            + "\nPlease consult a doctor.");
                    builder.setPositiveButton("OK", null);
                    builder.show();
                }
            }
        });
    }
}