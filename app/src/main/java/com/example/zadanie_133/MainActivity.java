package com.example.zadanie_133;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "MyPrefsFile";
    private static final String COUNTER_KEY = "LaunchCounter";

    private TextView counterTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        counterTextView = findViewById(R.id.counterTextView);


        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        int counter = prefs.getInt(COUNTER_KEY, 0);


        counter++;


        SharedPreferences.Editor editor = prefs.edit();
        editor.putInt(COUNTER_KEY, counter);
        editor.apply();


        counterTextView.setText("Aplikacja uruchomiona: " + counter + " razy");
    }
}
