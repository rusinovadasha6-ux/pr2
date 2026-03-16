package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {

    private TextView tvAllData;
    private Button btnBack;
    private UserData userData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        userData = (UserData) getIntent().getSerializableExtra("userData");

        tvAllData = findViewById(R.id.tv_all_data);
        btnBack = findViewById(R.id.btn_back);

        if (userData != null) {
            String allData = "=== ВСЕ ВВЕДЕННЫЕ ДАННЫЕ ===\n\n" +
                    "Имя и фамилия: " + userData.getFullName() + "\n" +
                    "Дата: " + userData.getDate() + "\n" +
                    "Пароль: " + userData.getPassword() + "\n" +
                    "Название проекта: " + userData.getProjectName() + "\n" +
                    "Комментарий: " + userData.getComment();

            tvAllData.setText(allData);
        }

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ThirdActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            }
        });
    }
}