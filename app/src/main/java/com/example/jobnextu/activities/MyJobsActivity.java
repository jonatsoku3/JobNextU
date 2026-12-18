package com.example.jobnextu.activities;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.jobnextu.R;
import com.example.jobnextu.adapters.JobAdapter;
import com.example.jobnextu.database.DBHelper;
import com.example.jobnextu.models.Job;
import com.example.jobnextu.utils.SessionManager;

import java.util.List;

public class MyJobsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    DBHelper dbHelper;
    SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_jobs);

        recyclerView = findViewById(R.id.recyclerViewMyJobs);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DBHelper(this);
        sessionManager = new SessionManager(this);

        int userId = sessionManager.getUserId();

        List<Job> jobs = dbHelper.getJobsByOwner(userId);
        JobAdapter adapter = new JobAdapter(this, jobs, true); // <- true = เจ้าของ
        recyclerView.setAdapter(adapter);
    }
}
