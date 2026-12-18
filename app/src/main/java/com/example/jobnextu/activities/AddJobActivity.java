package com.example.jobnextu.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.jobnextu.R;
import com.example.jobnextu.database.DBHelper;
import com.example.jobnextu.models.Job;
import com.example.jobnextu.utils.SessionManager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddJobActivity extends AppCompatActivity {

    EditText etTitle, etDesc, etSalary, etLocation;
    Button btnPost;
    DBHelper dbHelper;
    SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_job);

        etTitle = findViewById(R.id.etTitle);
        etDesc = findViewById(R.id.etDesc);
        etSalary = findViewById(R.id.etSalary);
        etLocation = findViewById(R.id.etLocation);
        btnPost = findViewById(R.id.btnPost);

        dbHelper = new DBHelper(this);
        sessionManager = new SessionManager(this);

        btnPost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = etTitle.getText().toString().trim();
                String desc = etDesc.getText().toString().trim();
                String salary = etSalary.getText().toString().trim();
                String location = etLocation.getText().toString().trim();

                if (title.isEmpty() || desc.isEmpty() || salary.isEmpty() || location.isEmpty()) {
                    Toast.makeText(AddJobActivity.this, "กรุณากรอกข้อมูลให้ครบถ้วน", Toast.LENGTH_SHORT).show();
                    return;
                }

                int ownerId = sessionManager.getUserId();
                String dateNow = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());

                Job job = new Job(-1, ownerId, title, desc, salary, location, dateNow);
                long result = dbHelper.addJob(job);

                if (result != -1) {
                    Toast.makeText(AddJobActivity.this, "โพสต์งานสำเร็จ", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(AddJobActivity.this, HomeActivity.class));
                    finish();
                } else {
                    Toast.makeText(AddJobActivity.this, "เกิดข้อผิดพลาด", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
