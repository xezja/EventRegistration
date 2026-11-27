
package com.Glodo.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class EventActivity extends AppCompatActivity {

    private boolean isRelativeLayout = false;
    private String email = "";
    private String status = "Registration status";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (savedInstanceState != null) {
            isRelativeLayout = savedInstanceState.getBoolean("layout");
            email = savedInstanceState.getString("email", "");
            status = savedInstanceState.getString(
                    "status", "Registration status");
        }

        loadLayout();
    }

    private void loadLayout() {

        // Select LinearLayout or RelativeLayout
        if (isRelativeLayout) {
            setContentView(R.layout.activity_event_relative);
        } else {
            setContentView(R.layout.activity_event_linear);
        }

        // Connect the Views
        EditText emailInput = findViewById(R.id.email_input);
        TextView statusText = findViewById(R.id.status_text);
        Button registerButton = findViewById(R.id.register_button);
        Button switchButton = findViewById(R.id.switch_button);

        emailInput.setText(email);
        statusText.setText(status);

        // Register button
        registerButton.setOnClickListener(v -> {

            email = emailInput.getText().toString().trim();

            if (email.isEmpty()) {
                status = "Enter your student email first.";
            } else {
                status = "Registered: " + email;
            }

            statusText.setText(status);
        });

        // Switch between layouts
        switchButton.setOnClickListener(v -> {

            email = emailInput.getText().toString();
            isRelativeLayout = !isRelativeLayout;

            loadLayout();
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {

        EditText emailInput = findViewById(R.id.email_input);

        outState.putBoolean("layout", isRelativeLayout);
        outState.putString("email", emailInput.getText().toString());
        outState.putString("status", status);

        super.onSaveInstanceState(outState);
    }
}
