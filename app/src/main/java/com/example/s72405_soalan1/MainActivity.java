package com.example.s72405_soalan1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    private EditText editTextBillAmount;
    private RadioGroup radioGroupTip;
    private Button buttonCalculate;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
// Initialize views
        editTextBillAmount = findViewById(R.id.editTextBillAmount);
        radioGroupTip = findViewById(R.id.radioGroupTip);
        buttonCalculate = findViewById(R.id.buttonCalculate);
// Set click listener for Calculate button
        buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateTip();
            }
        });
    }
    private void calculateTip() {
// Get bill amount input
        String billAmountStr = editTextBillAmount.getText().toString().trim();
// Validation 1: Check if bill amount is empty
        if (billAmountStr.isEmpty()) {
            editTextBillAmount.setError("Bill amount cannot be empty");
            return;
        }
// Convert to double
        double billAmount;
        try {
            billAmount = Double.parseDouble(billAmountStr);
        } catch (NumberFormatException e) {
            editTextBillAmount.setError("Invalid number format");
            return;
        }
// Validation 2: Check if bill amount is greater than 0
        if (billAmount <= 0) {
            editTextBillAmount.setError("Bill amount must be greater than 0");
            return;
        }
// Get selected radio button ID
        int selectedRadioId = radioGroupTip.getCheckedRadioButtonId();
// Validation 3: Check if tip percentage is selected
        if (selectedRadioId == -1) {
            Toast.makeText(this, "Please select a tip percentage", Toast.LENGTH_SHORT).show();
            return;
        }
// Get tip percentage based on selected radio button
        double tipPercentage = 0;
        if (selectedRadioId == R.id.radioButton5) {
            tipPercentage = 5.0;
        } else if (selectedRadioId == R.id.radioButton10) {
            tipPercentage = 10.0;
        } else if (selectedRadioId == R.id.radioButton15) {
            tipPercentage = 15.0;
        }
// Calculate tip amount
        double tipAmount = billAmount * (tipPercentage / 100.0);
// Display result in Toast
        String message = String.format("Tip Amount: RM%.2f", tipAmount);
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}