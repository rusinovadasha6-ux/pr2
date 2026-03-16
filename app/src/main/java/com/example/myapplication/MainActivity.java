package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etFullName, etDate, etPassword;
    private Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // ИСПРАВЛЕНО: было R.activity_main

        etFullName = findViewById(R.id.et_full_name);
        etDate = findViewById(R.id.et_date);
        etPassword = findViewById(R.id.et_password);
        btnRegister = findViewById(R.id.btn_register);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String fullName = etFullName.getText().toString().trim();
                String date = etDate.getText().toString().trim();
                String password = etPassword.getText().toString().trim();




                UserData userData = new UserData(fullName, date, password);

                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("userData", userData);
                startActivity(intent);
            }
        });
    }
}