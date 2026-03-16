package com.example.myapplication; // или com.myapplication, в зависимости от вашего пакета

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView tvFullName, tvDate, tvPassword;
    private EditText etProjectName, etComment;
    private Button btnContinue;
    private UserData userData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        // Получаем данные из первой активности
        userData = (UserData) getIntent().getSerializableExtra("userData");

        // Инициализируем view элементы
        tvFullName = findViewById(R.id.tv_full_name);
        tvDate = findViewById(R.id.tv_date);
        tvPassword = findViewById(R.id.tv_password);
        etProjectName = findViewById(R.id.et_project_name);
        etComment = findViewById(R.id.et_comment);
        btnContinue = findViewById(R.id.btn_continue);

        // Отображаем полученные данные
        if (userData != null) {
            tvFullName.setText("ФИО: " + userData.getFullName());
            tvDate.setText("Дата: " + userData.getDate());
            tvPassword.setText("Пароль: " + userData.getPassword());
        }

        btnContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String projectName = etProjectName.getText().toString().trim();
                String comment = etComment.getText().toString().trim();

                if (projectName.isEmpty() || comment.isEmpty()) {
                    Toast.makeText(SecondActivity.this, "Заполните все поля", Toast.LENGTH_SHORT).show();
                    return;
                }

                userData.setProjectName(projectName);
                userData.setComment(comment);

                Intent intent = new Intent(SecondActivity.this, ThirdActivity.class);
                intent.putExtra("userData", userData);
                startActivity(intent);
            }
        });
    }
}