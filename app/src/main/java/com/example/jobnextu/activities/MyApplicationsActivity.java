package com.example.jobnextu.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.jobnextu.R;
import com.example.jobnextu.adapters.ApplicationAdapter;
import com.example.jobnextu.database.DBHelper;
import com.example.jobnextu.models.Application;
import com.example.jobnextu.models.Job;
import com.example.jobnextu.utils.SessionManager;

import java.util.ArrayList;
import java.util.List;

public class MyApplicationsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    DBHelper dbHelper;
    SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_applications);

        recyclerView = findViewById(R.id.recyclerViewMyApplications);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DBHelper(this);
        sessionManager = new SessionManager(this);

        int studentId = sessionManager.getUserId();
        List<Application> apps = dbHelper.getMyApplications(studentId);

        List<Job> jobs = new ArrayList<>();
        for (Application app : apps) {
            Job job = dbHelper.getJobById(app.getJobId());
            jobs.add(job);
        }

        ApplicationAdapter adapter = new ApplicationAdapter(this, apps, jobs);
        recyclerView.setAdapter(adapter);
    }
}
