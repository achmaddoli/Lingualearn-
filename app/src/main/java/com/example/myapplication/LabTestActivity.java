package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import java.util.ArrayList;
import java.util.HashMap;

public class LabTestActivity extends AppCompatActivity {
    private String[][] packages = {
            {"Package 1: Complete Language Learning", "999"},
            {"Package 2: Basic Language Learning", "299"},
            {"Package 3: Special Pronunciation Practice", "899"},
            {"Package 4: Vocabulary Mastery", "499"},
            {"Package 5: Listening Skills Enhancement", "699"},
    };

    private String[] package_details = {
            "Basic Vocabulary Building\n" +
                    "Listening Comprehension Practice\n" +
                    "Reading Proficiency Test\n" +
                    "Grammar Essentials\n" +
                    "Culture and Language Insights\n" +
                    "Pronunciation Practice\n",
            "Conversation Practice - Intermediate Level\n",
            "Comprehensive Language Proficiency Assessment\n" +
                    "Grammar Mastery Test\n" +
                    "Cultural Fluency Assessment\n" +
                    "Reading Comprehension Evaluation\n" +
                    "Listening Skills Development\n" +
                    "Japanese Language Basics\n" +
                    "Hiragana and Katakana Mastery\n" +
                    "Korean Alphabet (Hangul) Mastery\n" +
                    "Basic Korean Phrases\n" +
                    "Mandarin Pronunciation and Tones\n" +
                    "Speaking Proficiency Test",
            "Advanced Vocabulary Development\n" +
                    "Specialized Terminology\n",
            "Listening Comprehension Advanced\n" +
                    "Accurate Pronunciation\n"
    };

    HashMap<String, String> item;
    ArrayList<HashMap<String, String>> list;
    SimpleAdapter sa;
    Button btnGoToCart, btnBack;
    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab_test);

        btnGoToCart = findViewById(R.id.buttonLTGoToChart);
        btnBack = findViewById(R.id.buttonLTBack);
        listView = findViewById(R.id.listViewLT);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LabTestActivity.this, HomeActivity.class));
            }
        });

        list = new ArrayList<>();
        for (int i=0; i<packages.length; i++) {
            item = new HashMap<>();
            item.put("line1", packages[i][0]);
            item.put("line2", "");
            item.put("line3", "");
            item.put("line4", "");
            item.put("line5", "Total Cost: " + packages[i][1] + "/-");
            list.add(item);
        }

        sa = new SimpleAdapter(this, list,
                R.layout.multi_lines,
                new String[] {"line1", "line2", "line3", "line4", "line5"},
                new int[] {R.id.line_a, R.id.line_b, R.id.line_c, R.id.line_d, R.id.line_e}
        );

        listView.setAdapter(sa);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent it = new Intent(LabTestActivity.this, LabTestDetailsActivity.class);
                it.putExtra("text1", packages[i][0]);
                it.putExtra("text2", package_details[i]);
                it.putExtra("text3", packages[i][1]);
                startActivity(it);
            }
        });
        btnGoToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LabTestActivity.this,CartLabActivity.class));
            }
        });

    }
}