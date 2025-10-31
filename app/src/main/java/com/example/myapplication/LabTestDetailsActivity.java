package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class LabTestDetailsActivity extends AppCompatActivity {

    TextView tvPackageName, tvTotalCost, edDetails;
    Button btnAddToCart, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab_test_details);

        // Inisialisasi komponen dari layout
        tvPackageName = findViewById(R.id.textViewLDPackageName);
        tvTotalCost = findViewById(R.id.textViewLDTotalCost);
        edDetails = findViewById(R.id.editTextLDTextMultiline);
        btnAddToCart = findViewById(R.id.buttonLDAddToCart);
        btnBack = findViewById(R.id.buttonLDBack);

        // Mendapatkan data yang dikirim melalui Intent dari LabTestActivity
        Intent intent = getIntent();
        String packageName = intent.getStringExtra("text1");
        String details = intent.getStringExtra("text2");
        String totalCost = intent.getStringExtra("text3");

        // Menetapkan nilai ke TextView dan EditText
        tvPackageName.setText(packageName);
        edDetails.setText(details);
        tvTotalCost.setText("Total Cost : " + totalCost);

        // Mendefinisikan aksi ketika tombol "Back" diklik
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LabTestDetailsActivity.this, LabTestActivity.class));
                finish(); // Menutup aktivitas LabTestDetailsActivity setelah kembali ke LabTestActivity
            }
        });


        btnAddToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Mengambil username dari SharedPreferences
                SharedPreferences sharedPreferences = getSharedPreferences("shared_prefs", Context.MODE_PRIVATE);
                String username = sharedPreferences.getString("username", "");

                // Mendapatkan nama produk dan harga dari TextView
                String product = tvPackageName.getText().toString();
                float price = Float.parseFloat(totalCost);

                // Inisialisasi objek Database
                Database db = new Database(getApplicationContext());

                // Memeriksa apakah produk sudah ada di keranjang
                if (db.checkCart(username, product) == 1) {
                    Toast.makeText(getApplicationContext(), "Product Already Added", Toast.LENGTH_SHORT).show();
                } else {
                    // Menambahkan produk ke keranjang
                    db.addCart(username, product, price, "lab");
                    Toast.makeText(getApplicationContext(), "Product Added to Cart", Toast.LENGTH_SHORT).show();


                    finish();
                }
            }
        });
    }
}