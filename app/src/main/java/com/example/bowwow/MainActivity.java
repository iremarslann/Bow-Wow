package com.example.bowwow;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

public class MainActivity extends AppCompatActivity {
    EditText weightEditText;
    CheckBox trimCheckBox, fleaCheckBox, massageCheckBox;
    TextView priceTextView;

    Button calculateButton, orderButton;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        weightEditText = findViewById(R.id.editTextNumber);
        trimCheckBox = findViewById(R.id.trimCheckbox);
        fleaCheckBox = findViewById(R.id.fleaCheckbox);
        massageCheckBox = findViewById(R.id.massageCheckbox);
        priceTextView = findViewById(R.id.priceTextView);

        Button calculateButton = findViewById(R.id.calculateButton);
        Button resetButton = findViewById(R.id.resetButton);
        Button orderButton = findViewById(R.id.orderButton);

        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculateCost();
            }
        });

        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                resetFields();
            }
        });

        orderButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                placeOrder();
            }
        });

    }

    private void calculateCost() {
        // Get the weight of the dog from the EditText
        int weight = Integer.parseInt(weightEditText.getText().toString());

        // Calculate base cost based on weight
        double baseCost;
        if (weight < 30) {
            baseCost = 35.00;
        } else if (weight < 50) {
            baseCost = 45.00;
        } else {
            baseCost = 55.00;
        }

        // Add additional services cost
        if (trimCheckBox.isChecked()) {
            baseCost += 5.00;
        }
        if (fleaCheckBox.isChecked()) {
            baseCost += 10.00;
        }
        if (massageCheckBox.isChecked()) {
            baseCost += 20.00;
        }

        // Display the total cost
        priceTextView.setText(String.format("$%.2f", baseCost));
    }

    private void resetFields() {
        // Reset all fields to their default values
        weightEditText.setText("");
        trimCheckBox.setChecked(false);
        fleaCheckBox.setChecked(false);
        massageCheckBox.setChecked(false);
        priceTextView.setText("");
    }

    private void placeOrder() {
        // Display a Toast message indicating the order has been placed
        Toast.makeText(this, "Order placed!", Toast.LENGTH_SHORT).show();

        // Reset all fields after placing the order
        resetFields();
    }

}