package com.example.pyq;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;

public class spinner extends AppCompatActivity {

    Spinner spinner1,spinner2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_spinner);

        spinner1 = findViewById(R.id.spinner1);
        spinner2 = findViewById(R.id.spinner2);

        String [] names = new String[] {"Category 1", "Category 2", "Category 3"};
        String [] val1 = new String[] {"Value 1", "sldfh", "sdlhj", "sdlkj"};
        String [] val2 = new String[] {"Value 2", "sldfh", "sdlhj", "sdlkj"};
        String [] val3 = new String[] {"Value 3", "sldfh", "sdlhj", "sdlkj"};

        ArrayAdapter<String> adapter1 = new ArrayAdapter(this,android.R.layout.simple_spinner_item,names);
        spinner1.setAdapter(adapter1);

        ArrayAdapter<String> adapter2 = new ArrayAdapter(this,android.R.layout.simple_spinner_item,val1);
        spinner2.setAdapter(adapter2);

        ArrayAdapter<String> adapter3 = new ArrayAdapter(this,android.R.layout.simple_spinner_item,val2);
        spinner2.setAdapter(adapter3);

        ArrayAdapter<String> adapter4 = new ArrayAdapter(this,android.R.layout.simple_spinner_item,val3);
        spinner2.setAdapter(adapter4);


       spinner1.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
           @Override
           public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
               if(position == 0) {
                   spinner2.setAdapter(adapter2);
               } else if (position == 1) {
                   spinner2.setAdapter(adapter3);
               } else if (position == 2) {
                   spinner2.setAdapter(adapter4);
               }
           }

           @Override
           public void onNothingSelected(AdapterView<?> parent) {
           }
       });

    }
}