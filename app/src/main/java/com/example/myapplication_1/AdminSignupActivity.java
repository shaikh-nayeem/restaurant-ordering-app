package com.example.myapplication_1;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AdminSignupActivity extends AppCompatActivity {

    Button signupButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_signup);

        signupButton = findViewById(R.id.signupButton);

        signupButton.setOnClickListener(view -> {
            Toast.makeText(AdminSignupActivity.this, "Signed up!", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(AdminSignupActivity.this, AdminLoginActivity.class));
        });
    }
}

