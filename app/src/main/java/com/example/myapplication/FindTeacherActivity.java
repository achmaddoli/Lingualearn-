package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class FindTeacherActivity extends AppCompatActivity {
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_find_teacher);
            CardView exit = findViewById(R.id.cardFDBack);
            exit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    startActivity(new Intent(FindTeacherActivity.this, HomeActivity.class));
                }
            });

            CardView ftbahasa = findViewById(R.id.cardFTBahasa);
            ftbahasa.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent it = new Intent(FindTeacherActivity.this, TeacherDetailsActivity.class);
                    it.putExtra("title", "Bahasa");
                    startActivity(it);
                }
            });

            CardView ftenglish = findViewById(R.id.cardFTEnglish);
            ftenglish.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent it = new Intent(FindTeacherActivity.this, TeacherDetailsActivity.class);
                    it.putExtra("title", "English");
                    startActivity(it);
                }
            });

            CardView ftmandarin = findViewById(R.id.cardFTMandarin);
            ftmandarin.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent it = new Intent(FindTeacherActivity.this, TeacherDetailsActivity.class);
                    it.putExtra("title", "Mandarin");
                    startActivity(it);
                }
            });

            CardView ftjapanese = findViewById(R.id.cardFTJapanese);
            ftjapanese.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent it = new Intent(FindTeacherActivity.this, TeacherDetailsActivity.class);
                    it.putExtra("title", "Japanese");
                    startActivity(it);
                }
            });

            CardView ftkorean = findViewById(R.id.cardFTKorean);
            ftkorean.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent it = new Intent(FindTeacherActivity.this, TeacherDetailsActivity.class);
                    it.putExtra("title", "Korea");
                    startActivity(it);
                }
            });
    }
}