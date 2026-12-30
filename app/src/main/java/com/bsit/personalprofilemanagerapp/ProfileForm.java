package com.bsit.personalprofilemanagerapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileForm extends AppCompatActivity {
    Button btnHome;

    EditText etName, etEmail, etAge, etPhone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile_form);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnHome = findViewById(R.id.btnSubmit);
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etAge = findViewById(R.id.etAge);
        etPhone = findViewById(R.id.etPhone);

        // Go back to Home
        btnHome.setOnClickListener(v -> {

            String name = etName.getText().toString();
            String email = etEmail.getText().toString();
            String age = etAge.getText().toString();
            String phone = etPhone.getText().toString();

            //Go Back to Main Activity
            Intent homeIntent = new Intent(ProfileForm.this, DisplayProfile.class);

            homeIntent.putExtra("name", name);
            homeIntent.putExtra("email", email);
            homeIntent.putExtra("age", age);
            homeIntent.putExtra("phone", phone);

            startActivity(homeIntent); //Start Main Activity
        });


    }
}