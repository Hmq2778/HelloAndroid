package com.example.helloworld;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * 实验1：第一个 Android 工程的主界面。
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button startButton = findViewById(R.id.btn_start);
        startButton.setOnClickListener(v ->
                Toast.makeText(this, R.string.toast_message, Toast.LENGTH_SHORT).show());
    }
}
