
package com.Glodo.myapplication;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private int count = 5;
    private TextView countText;
    private Button countButton;

    private static final String TAG = "Glodo";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Log.d(TAG, "onCreate");

        countText = findViewById(R.id.count_text);
        countButton = findViewById(R.id.count_button);

        // Restore count after screen rotation
        if (savedInstanceState != null) {
            count = savedInstanceState.getInt("count", 5);
        }

        countText.setText("Jannah's Count: " + count);

        // Part 1: Counter button click listener
        countButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count = count + 1;
                countText.setText("Jannah's Count: " + count);
            }
        });

        // Part 2: Event Registration navigation
        Button eventButton = findViewById(R.id.event_button);

        eventButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    EventActivity.class
            );

            startActivity(intent);
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart");
    }

    // Save count before screen rotation
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt("count", count);
        super.onSaveInstanceState(outState);
    }
}
