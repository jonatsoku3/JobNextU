package com.example.jobnextu.activities;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.jobnextu.R;
import com.example.jobnextu.database.DBHelper;
import com.example.jobnextu.models.Job;
import com.example.jobnextu.utils.SessionManager;

public class JobDetailActivity extends AppCompatActivity {

    TextView tvTitle, tvDesc, tvSalary, tvLocation, tvDate;
    Button btnApplyOrManage;

    DBHelper dbHelper;
    SessionManager sessionManager;

    int jobId;
    int currentUserId;
    Job job;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_job_detail);

        tvTitle = findViewById(R.id.tvDetailTitle);
        tvDesc = findViewById(R.id.tvDetailDescription);
        tvSalary = findViewById(R.id.tvDetailSalary);
        tvLocation = findViewById(R.id.tvDetailLocation);
        tvDate = findViewById(R.id.tvDetailDate);
        btnApplyOrManage = findViewById(R.id.btnApplyOrManage);

        dbHelper = new DBHelper(this);
        sessionManager = new SessionManager(this);

        jobId = getIntent().getIntExtra("job_id", -1);
        currentUserId = sessionManager.getUserId();

        job = dbHelper.getJobById(jobId);


        if (job == null) {
            Toast.makeText(this, "ไม่พบบงานนี้", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Set UI
        tvTitle.setText(job.getTitle());
        tvDesc.setText(job.getDescription());
        tvSalary.setText("💰 " + job.getSalary() + " บาท");
        tvLocation.setText("📍 " + job.getLocation());
        tvDate.setText("📅 โพสต์เมื่อ: " + job.getCreatedAt());

        // ถ้าเป็นเจ้าของงาน → จัดการผู้สมัคร
        if (job.getOwnerId() == currentUserId) {
            btnApplyOrManage.setText("📋 จัดการผู้สมัคร");
            btnApplyOrManage.setOnClickListener(v -> {
                Intent intent = new Intent(this, ApplicantsActivity.class);
                intent.putExtra("job_id", jobId);
                startActivity(intent);
            });
        }
        // ถ้าไม่ใช่เจ้าของ → สมัครงาน
        else {
            boolean hasApplied = dbHelper.hasApplied(jobId, currentUserId);

            if (hasApplied) {
                btnApplyOrManage.setText("✅ สมัครแล้ว");
                btnApplyOrManage.setEnabled(false);
            } else {
                btnApplyOrManage.setText("✅ สมัครงานนี้");
                btnApplyOrManage.setOnClickListener(v -> {
                    boolean applied = dbHelper.applyJob(jobId, currentUserId);
                    if (applied) {
                        Toast.makeText(this, "สมัครงานเรียบร้อย", Toast.LENGTH_SHORT).show();
                        btnApplyOrManage.setText("✅ สมัครแล้ว");
                        btnApplyOrManage.setEnabled(false);
                    } else {
                        Toast.makeText(this, "สมัครงานล้มเหลว", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        }
    }
}
