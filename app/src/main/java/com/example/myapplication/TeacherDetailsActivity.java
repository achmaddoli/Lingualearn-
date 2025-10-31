package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.HashMap;

public class TeacherDetailsActivity extends AppCompatActivity {

    // Teacher details arrays
    private String[][] teacher_details1 = {
            {"Teacher Name: John Smith", "Bahasa Level: Elementary", "Exp: 10 yrs", "Mobile No: 1234567890", "$50"},
            {"Teacher Name: Sarah Johnson", "Bahasa Level: Intermediate", "Exp: 8 yrs", "Mobile No: 9876543210", "$60"},
            {"Teacher Name: Michael Brown", "Bahasa Level: Upper-Intermediate", "Exp: 12 yrs", "Mobile No: 5554443333", "$55"},
            {"Teacher Name: Emily Davis", "Bahasa Level: Advanced", "Exp: 6 yrs", "Mobile No: 1112223333", "$45"},
            {"Teacher Name: Samantha Thompson", "Bahasa Level: Proficient", "Exp: 11 yrs", "Mobile No: 9990001111", "$55"}
    };

    private String[][] teacher_details2 = {
            {"Teacher Name: Robert Wilson", "English Level: Elementary", "Exp: 15 yrs", "Mobile No: 9998887777", "$65"},
            {"Teacher Name: Jennifer Lee", "English Level: Intermediate", "Exp: 9 yrs", "Mobile No: 2223334444", "$55"},
            {"Teacher Name: David Miller", "English Level: Upper-Intermediate", "Exp: 7 yrs", "Mobile No: 8887776666", "$50"},
            {"Teacher Name: Olivia Clark", "English Level: Advanced", "Exp: 11 yrs", "Mobile No: 6665554444", "$60"},
            {"Teacher Name: Sophia Baker", "English Level: Proficient", "Exp: 8 yrs", "Mobile No: 7778889999", "$45"}
    };

    private String[][] teacher_details3 = {
            {"Teacher Name: Samantha Hall", "Mandarin Level: Elementary", "Exp: 13 yrs", "Mobile No: 3334445555", "$70"},
            {"Teacher Name: Daniel White", "Mandarin Level: Intermediate", "Exp: 8 yrs", "Mobile No: 7778889999", "$65"},
            {"Teacher Name: Emma Wilson", "Mandarin Level: Upper-Intermediate", "Exp: 10 yrs", "Mobile No: 4445556666", "$55"},
            {"Teacher Name: Matthew Taylor", "Mandarin Level: Advanced", "Exp: 14 yrs", "Mobile No: 5556667777", "$75"},
            {"Teacher Name: Alexander Harris", "Mandarin Level: Proficient", "Exp: 9 yrs", "Mobile No: 2223334444", "$60"}
    };

    private String[][] teacher_details4 = {
            {"Teacher Name: Sophia Moore", "Japanese Level: Elementary", "Exp: 9 yrs", "Mobile No: 9991112222", "$40"},
            {"Teacher Name: Ethan Brown", "Japanese Level: Intermediate", "Exp: 11 yrs", "Mobile No: 2221113333", "$65"},
            {"Teacher Name: Ava Anderson", "Japanese Level: Upper-Intermediate", "Exp: 12 yrs", "Mobile No: 7779991111", "$60"},
            {"Teacher Name: Lucas Garcia", "Japanese Level: Advanced", "Exp: 8 yrs", "Mobile No: 8889991111", "$55"},
            {"Teacher Name: Isabella Young", "Japanese Level: Proficient", "Exp: 7 yrs", "Mobile No: 3334445555", "$50"}
    };

    private String[][] teacher_details5 = {
            {"Teacher Name: Olivia Wilson", "Korean Level: Elementary", "Exp: 10 yrs", "Mobile No: 5556667777", "$50"},
            {"Teacher Name: Noah Martinez", "Korean Level: Intermediate", "Exp: 13 yrs", "Mobile No: 3334445555", "$70"},
            {"Teacher Name: Isabella Taylor", "Korean Level: Upper-Intermediate", "Exp: 11 yrs", "Mobile No: 6667778888", "$65"},
            {"Teacher Name: Mason Thompson", "Korean Level: Advanced", "Exp: 9 yrs", "Mobile No: 4445556666", "$55"},
            {"Teacher Name: Elijah Carter", "Korean Level: Proficient", "Exp: 12 yrs", "Mobile No: 7778889999", "$60"}
    };

    TextView tv;
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_details);

        tv = findViewById(R.id.textViewDDTitle);
        btn = findViewById(R.id.buttonDDBack);

        Intent it = getIntent();
        String title = it.getStringExtra("title");
        tv.setText(title);

        String[][] teacher_details;

        // Select teacher_details array based on title
        if (title.equals("Bahasa")) {
            teacher_details = teacher_details1;
        } else if (title.equals("English")) {
            teacher_details = teacher_details2;
        } else if (title.equals("Mandarin")) {
            teacher_details = teacher_details3;
        } else if (title.equals("Japanese")) {
            teacher_details = teacher_details4;
        } else {
            teacher_details = teacher_details5;
        }

        ArrayList<HashMap<String, String>> list = new ArrayList<>();

        for (int i = 0; i < teacher_details.length; i++) {
            HashMap<String, String> item = new HashMap<>();
            item.put("line1", teacher_details[i][0]);
            item.put("line2", teacher_details[i][1]);
            item.put("line3", teacher_details[i][2]);
            item.put("line4", teacher_details[i][3]);
            item.put("line5", "Cons Fees: " + teacher_details[i][4]);
            list.add(item);
        }

        SimpleAdapter sa = new SimpleAdapter(this, list,
                R.layout.multi_lines,
                new String[]{"line1", "line2", "line3", "line4", "line5"},
                new int[]{R.id.line_a, R.id.line_b, R.id.line_c, R.id.line_d, R.id.line_e});

        ListView lst = findViewById(R.id.listViewDD);
        lst.setAdapter(sa);

        lst.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent it = new Intent(TeacherDetailsActivity.this, BookAppointmentActivity.class);
                it.putExtra("text1", title);
                it.putExtra("text2", teacher_details[i][0]);
                it.putExtra("text3", teacher_details[i][1]);
                it.putExtra("text4", teacher_details[i][3]);
                it.putExtra("text5", teacher_details[i][4]);
                startActivity(it);
            }
        });

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(TeacherDetailsActivity.this, FindTeacherActivity.class));
            }
        });
    }
}
