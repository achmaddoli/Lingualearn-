package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LabTestBookActivity extends AppCompatActivity {

    EditText edname, edaddress, edcontact, edpincode;
    Button btnBooking;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab_test_book);

        edname = findViewById(R.id.editTextLTBFullname);
        edaddress = findViewById(R.id.editTextLTBAddress);
        edcontact = findViewById(R.id.editTextLTBContact);
        edpincode = findViewById(R.id.editTextLTBPincode);
        btnBooking = findViewById(R.id.buttonLTBBooking);

        Intent intent = getIntent();
        String priceString = intent.getStringExtra("price");
        String date = intent.getStringExtra("date");
        String time = intent.getStringExtra("time");

        // Check if priceString is not null to avoid NullPointerException
        if (priceString != null && !priceString.isEmpty()) {
            // Split the priceString based on ":" to get the actual price value
            String[] parts = priceString.split(":");
            if (parts.length >= 2) {
                try {
                    // Remove any extra characters like "$" and convert to float
                    String cleanPriceString = parts[1].replace("$", "").trim();
                    float price = Float.parseFloat(cleanPriceString);

                    btnBooking.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            String name = edname.getText().toString().trim();
                            String address = edaddress.getText().toString().trim();
                            String contact = edcontact.getText().toString().trim();
                            String pincodeStr = edpincode.getText().toString().trim();

                            if (name.isEmpty() || address.isEmpty() || contact.isEmpty() || pincodeStr.isEmpty()) {
                                Toast.makeText(getApplicationContext(), "Please fill all details", Toast.LENGTH_SHORT).show();
                                return;
                            }

                            int pincode = Integer.parseInt(pincodeStr);

                            SharedPreferences sharedPreferences = getSharedPreferences("shared_prefs", Context.MODE_PRIVATE);
                            String username = sharedPreferences.getString("username", "");

                            Database db = new Database(getApplicationContext());

                            db.addOrder(username, name, address, contact, pincode, date, time, price, "lab");

                            // Menghapus item "lab" dari keranjang belanja
                            db.removeCart(username, "lab");

                            Toast.makeText(getApplicationContext(), "Your booking is done successfully", Toast.LENGTH_LONG).show();
                            startActivity(new Intent(LabTestBookActivity.this, HomeActivity.class));
                        }
                    });
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Invalid price format", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(getApplicationContext(), "Invalid price data", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(getApplicationContext(), "Price data not found", Toast.LENGTH_SHORT).show();
        }
    }
}
