package com.example.nilaiactivity;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    CardView cv_nilai;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cv_nilai = findViewById(R.id.cv_nilai);

        cv_nilai.setOnClickListener(v -> {
            Intent x = new Intent(MainActivity.this, nilai.class);
            startActivity(x);
        });
    }
}