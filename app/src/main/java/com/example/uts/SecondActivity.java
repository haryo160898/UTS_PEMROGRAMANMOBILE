package com.example.uts;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        String username = getIntent().getStringExtra("USERNAME");
        if (username != null) {
            tvWelcome.setText(getString(R.string.name_label, username));
        }

        findViewById(R.id.btnActA).setOnClickListener(v -> startActivity(new Intent(this, ActivityA.class)));
        findViewById(R.id.btnActB).setOnClickListener(v -> startActivity(new Intent(this, ActivityB.class)));
        findViewById(R.id.btnActC).setOnClickListener(v -> startActivity(new Intent(this, ActivityC.class)));
        findViewById(R.id.btnActD).setOnClickListener(v -> startActivity(new Intent(this, ActivityD.class)));
    }
}