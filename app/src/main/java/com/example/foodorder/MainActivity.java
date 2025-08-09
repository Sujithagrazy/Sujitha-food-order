package com.example.foodorder;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Spinner foodSpinner;
    private EditText quantityEditText, nameEditText, addressEditText;
    private Button bookButton;
    private TextView confirmationTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        foodSpinner = findViewById(R.id.foodSpinner);
        quantityEditText = findViewById(R.id.quantityEditText);
        nameEditText = findViewById(R.id.nameEditText);
        addressEditText = findViewById(R.id.addressEditText);
        bookButton = findViewById(R.id.bookButton);
        confirmationTextView = findViewById(R.id.confirmationTextView);

        // Set up food spinner
        String[] foodItems = {"Pizza", "Burger", "Pasta", "Salad", "Sandwich"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, foodItems);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        foodSpinner.setAdapter(adapter);

        // Set click listener for book button
        bookButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bookFood();
            }
        });
    }

    private void bookFood() {
        // Get user inputs
        String foodItem = foodSpinner.getSelectedItem().toString();
        String quantityStr = quantityEditText.getText().toString();
        String name = nameEditText.getText().toString();
        String address = addressEditText.getText().toString();

        // Validate inputs
        if (quantityStr.isEmpty() || name.isEmpty() || address.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int quantity = Integer.parseInt(quantityStr);
        if (quantity <= 0) {
            Toast.makeText(this, "Quantity must be positive", Toast.LENGTH_SHORT).show();
            return;
        }

        // Display confirmation
        String confirmation = String.format("Booking confirmed!\n\n" +
                "Food: %s\n" +
                "Quantity: %d\n" +
                "Name: %s\n" +
                "Address: %s", foodItem, quantity, name, address);

        confirmationTextView.setText(confirmation);

        // Clear inputs
        quantityEditText.setText("");
        nameEditText.setText("");
        addressEditText.setText("");
    }
}