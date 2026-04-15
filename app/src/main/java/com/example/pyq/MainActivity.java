package com.example.pyq;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.*;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    Spinner branch_spin, sem_spin, exam_spin, year_spin;
    TextView sub_txt;
    Button btnFind, btnClear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        branch_spin = findViewById(R.id.branch_spin);
        sem_spin = findViewById(R.id.sem_spin);
        exam_spin = findViewById(R.id.exam_spin);
        year_spin = findViewById(R.id.year_spin);
        sub_txt = findViewById(R.id.sub_txt);
        btnFind = findViewById(R.id.btn_find);
        btnClear = findViewById(R.id.btn_clear);

        // Data for Spinners
        ArrayList<String> branches = new ArrayList<>(Arrays.asList("All", "CSE", "IT", "DSA"));
        ArrayList<String> semesters = new ArrayList<>(Arrays.asList("Semester 1", "Semester 2", "Semester 3", "Semester 4", "Semester 5", "Semester 6", "Semester 7", "Semester 8"));
        ArrayList<String> examTypes = new ArrayList<>(Arrays.asList("All", "Mid Sem", "End Sem"));
        ArrayList<String> years = new ArrayList<>(Arrays.asList("All", "2026", "2025", "2024", "2023"));

        // Adapters using custom layout for white text
        setupSpinner(branch_spin, branches);
        setupSpinner(sem_spin, semesters);
        setupSpinner(exam_spin, examTypes);
        setupSpinner(year_spin, years);

        // Selection Listener
        AdapterView.OnItemSelectedListener updateTextListener = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateSelectionText();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        };

        branch_spin.setOnItemSelectedListener(updateTextListener);
        sem_spin.setOnItemSelectedListener(updateTextListener);
        exam_spin.setOnItemSelectedListener(updateTextListener);
        year_spin.setOnItemSelectedListener(updateTextListener);

        // Find Papers Logic
        btnFind.setOnClickListener(v -> {
            String message = "Finding " + branch_spin.getSelectedItem() + " papers for " + sem_spin.getSelectedItem();
            Toast.makeText(getApplicationContext(), message, Toast.LENGTH_SHORT).show();
        });

        // Clear Selection Logic
        btnClear.setOnClickListener(v -> {
            branch_spin.setSelection(0);
            sem_spin.setSelection(0);
            exam_spin.setSelection(0);
            year_spin.setSelection(0);
            Toast.makeText(getApplicationContext(), "Filters Cleared", Toast.LENGTH_SHORT).show();
        });
    }

    private void setupSpinner(Spinner spinner, ArrayList<String> data) {
        // Use R.layout.spinner_item for white text color
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.spinner_item, data);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    private void updateSelectionText() {
        String selection = String.format("Selection: %s | %s\nType: %s | Year: %s",
                branch_spin.getSelectedItem(),
                sem_spin.getSelectedItem(),
                exam_spin.getSelectedItem(),
                year_spin.getSelectedItem());
        sub_txt.setText(selection);
    }
}
