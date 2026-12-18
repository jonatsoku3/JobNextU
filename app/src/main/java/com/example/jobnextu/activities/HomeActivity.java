package com.example.jobnextu.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.jobnextu.R;
import com.example.jobnextu.adapters.JobAdapter;
import com.example.jobnextu.database.DBHelper;
import com.example.jobnextu.models.Job;

import java.util.List;

public class HomeActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Button btnAddJob, btnMyJobs, btnMyApplications;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        recyclerView = findViewById(R.id.recyclerViewJobs);
        btnAddJob = findViewById(R.id.btnAddJob);
        btnMyJobs = findViewById(R.id.btnMyJobs);
        btnMyApplications = findViewById(R.id.btnMyApplications);

        dbHelper = new DBHelper(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Job> jobList = dbHelper.getAllJobs();
        JobAdapter jobAdapter = new JobAdapter(this, jobList, false); // ❗ false = ไม่ใช่เจ้าของ

        recyclerView.setAdapter(jobAdapter);

        btnAddJob.setOnClickListener(v -> startActivity(new Intent(this, AddJobActivity.class)));
        btnMyJobs.setOnClickListener(v -> startActivity(new Intent(this, MyJobsActivity.class)));
        btnMyApplications.setOnClickListener(v -> startActivity(new Intent(this, MyApplicationsActivity.class)));
    }
}