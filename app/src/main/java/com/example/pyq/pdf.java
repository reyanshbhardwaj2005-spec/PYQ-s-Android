package com.example.pyq;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.alamin5g.pdf.PDFView;

public class pdf extends AppCompatActivity {
    PDFView pdfView = findViewById(R.id.pdfView);
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        pdfView.fromAsset("wd.pdf")
                .enableSwipe(true)
                .swipeHorizontal(false)
                .enableDoubletap(true)
                .defaultPage(0)
                .load();
    }
}