package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView; // Import SearchView dari androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class OurLocationActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private List<Item> itemList;
    private ItemAdapter itemAdapter;
    private SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_our_location);

        searchView = findViewById(R.id.searchView);
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterList(newText);
                return true;
            }
        });

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        itemList = new ArrayList<>();
        // Populate itemList with your data
        itemList.add(new Item("Palembang", R.drawable.loc1));
        itemList.add(new Item("Aceh", R.drawable.loc2));
        itemList.add(new Item("Padang", R.drawable.loc3));
        itemList.add(new Item("Medan", R.drawable.loc4));
        itemList.add(new Item("Jambi", R.drawable.loc5));
        itemList.add(new Item("Bengkulu", R.drawable.loc6));
        itemList.add(new Item("Batam", R.drawable.loc7));
        itemList.add(new Item("Jakarta", R.drawable.loc8));
        itemList.add(new Item("Surabaya", R.drawable.loc9));
        itemList.add(new Item("Banjarmasin", R.drawable.loc10));
        itemList.add(new Item("Papua", R.drawable.loc11));

        itemAdapter = new ItemAdapter(this, itemList);
        recyclerView.setAdapter(itemAdapter);
    }

    private void filterList(String text) {
        List<Item> filteredList = new ArrayList<>();
        for (Item item : itemList) {
            if (item.getItemName().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }
        if (filteredList.isEmpty()) {
            Toast.makeText(this, "No data found", Toast.LENGTH_SHORT).show();
        } else {
            itemAdapter.setFilteredList(filteredList);
        }
    }
}
