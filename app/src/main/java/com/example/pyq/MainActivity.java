package com.example.pyq;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.*;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Spinner sub_spin, sem_spin;
    TextView sub_txt;
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        sub_spin = findViewById(R.id.sub_spin);
        sem_spin = findViewById(R.id.sem_spin);
        sub_txt = findViewById(R.id.sub_txt);
        btn = findViewById(R.id.btn);

        ArrayList <String> sem = new ArrayList<>();
        ArrayList <String> sub1 = new ArrayList<>();
        ArrayList <String> sub2 = new ArrayList<>();
        ArrayList <String> sub3 = new ArrayList<>();
        ArrayList <String> sub4 = new ArrayList<>();
        ArrayList <String> sub5 = new ArrayList<>();
        ArrayList <String> sub6 = new ArrayList<>();
        ArrayList <String> sub78 = new ArrayList<>();

        sem.add("Semester 1");
        sem.add("Semester 2");
        sem.add("Semester 3");
        sem.add("Semester 4");
        sem.add("Semester 5");
        sem.add("Semester 6");
        sem.add("Semester 7");
        sem.add("Semester 8");

        sub1.add("Engineering Mathematics-I");
        sub1.add("Health, Sports & Safety");
        sub1.add("FEE");
        sub1.add("Applied Science ");
        sub1.add("Computer Programming");
        sub1.add("Analog Electronics");
        sub1.add("EnvironmentalStudies");

        sub2.add("Engineering Mathematics-II");
        sub2.add("Digital Electronics");
        sub2.add("Data Structures");
        sub2.add("Communication Skills");
        sub2.add("Web Designing");
        sub2.add("Object Oriented Programming using C++");

        sub3.add("Discrete Mathematics");
        sub3.add("Design and Analysis of Algorithms");
        sub3.add("Computer Organization");
        sub3.add("Object Oriented Programming using Java ");
        sub3.add("Automata and Formal Languages");
        sub3.add("Database Management Systems");

        sub4.add("Software Engineering");
        sub4.add("Probability and Statistical & Numerical Methods");
        sub4.add("Operating System ");
        sub4.add("Computer Networks ");
        sub4.add("Microprocessor and Interfacing");
        sub4.add("Compiler Design");

        sub5.add("Enterprise Java");
        sub5.add("Information Security");
        sub5.add("Mathematics for Data Science");
        sub5.add("Professional Communication and Soft Skill");
        sub5.add("Machine Learning");
        sub5.add("Data Warehousing and Data Mining");
        sub5.add("Big Data");

        sub6.add("Artificial Intelligence");
        sub6.add("Distributed Database and Cloud Computing ");
        sub6.add("Organizational Behavior");
        sub6.add("Professional Ethics");
        sub6.add("Forecasting methods and applications");
        sub6.add("Full Stack Development");
        sub6.add("Object Oriented Analysis and Design");
        sub6.add("Internet of Things");
        sub6.add("Internet of Things");

        sub78.add("Data Analytics &Visualization");
        sub78.add("Data Analytics &Visualization");
        sub78.add("Soft Computing");
        sub78.add("Signal and Image Processing");
        sub78.add("Sensors Technology");
        sub78.add("GPU Computing");
        sub78.add("Deep Learning");
        sub78.add("Blockchain Technologies");
        sub78.add("Security & Privacy");
        sub78.add("Software Project Management");
        sub78.add("Operational Research");
        sub78.add("Research Methodology");

        ArrayAdapter<String> adapter = new ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, sem);
        sem_spin.setAdapter(adapter);

        ArrayAdapter<String> sub1_adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, sub1);
        sub_spin.setAdapter(sub1_adapter);

        ArrayAdapter<String> sub2_adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, sub2);
        sub_spin.setAdapter(sub2_adapter);

        ArrayAdapter<String> sub3_adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, sub3);
        sub_spin.setAdapter(sub3_adapter);

        ArrayAdapter<String> sub4_adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, sub4);
        sub_spin.setAdapter(sub4_adapter);

        ArrayAdapter<String> sub5_adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, sub5);
        sub_spin.setAdapter(sub5_adapter);

        ArrayAdapter<String> sub6_adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, sub6);
        sub_spin.setAdapter(sub6_adapter);

        ArrayAdapter<String> sub78_adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, sub78);
        sub_spin.setAdapter(sub78_adapter);

        sem_spin.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    sub_spin.setAdapter(sub1_adapter);
                    String selectedItem = sub_spin.getItemAtPosition(position).toString();
                    sub_txt.setText("Selected Semester : 1\nSelected Subject : " + selectedItem);
                } else if (position == 1) {
                    sub_spin.setAdapter(sub2_adapter);
                    String selectedItem = sub_spin.getItemAtPosition(position).toString();
                    sub_txt.setText("Selected Semester : 2\nSelected Subject : " + selectedItem);
                } else if (position == 2) {
                    sub_spin.setAdapter(sub3_adapter);
                    String selectedItem = sub_spin.getItemAtPosition(position).toString();
                    sub_txt.setText("Selected Semester : 3\nSelected Subject : " + selectedItem);
                } else if (position == 3) {
                    sub_spin.setAdapter(sub4_adapter);
                    String selectedItem = sub_spin.getItemAtPosition(position).toString();
                    sub_txt.setText("Selected Semester : 4\nSelected Subject : " + selectedItem);
                } else if (position == 4) {
                    sub_spin.setAdapter(sub5_adapter);
                    String selectedItem = sub_spin.getItemAtPosition(position).toString();
                    sub_txt.setText("Selected Semester : 5\nSelected Subject : " + selectedItem);
                } else if (position == 5) {
                    sub_spin.setAdapter(sub6_adapter);
                    String selectedItem = sub_spin.getItemAtPosition(position).toString();
                    sub_txt.setText("Selected Semester : 6\nSelected Subject : " + selectedItem);
                } else if (position == 6) {
                    sub_spin.setAdapter(sub78_adapter);
                    String selectedItem = sub_spin.getItemAtPosition(position).toString();
                    sub_txt.setText("Selected Semester : 7\nSelected Subject : " + selectedItem);
                } else if (position == 7) {
                    sub_spin.setAdapter(sub78_adapter);
                    String selectedItem = sub_spin.getItemAtPosition(position).toString();
                    sub_txt.setText("Selected Semester : 8\nSelected Subject : " + selectedItem);
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, pdf.class);
                startActivity(intent);
            }
        });
    }
}