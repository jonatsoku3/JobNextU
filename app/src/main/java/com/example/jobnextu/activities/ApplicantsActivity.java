package com.example.jobnextu.activities;


import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.jobnextu.R;
import com.example.jobnextu.adapters.ApplicantAdapter;
import com.example.jobnextu.database.DBHelper;
import com.example.jobnextu.models.Application;

import java.util.List;

public class ApplicantsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    DBHelper dbHelper;
    int jobId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_applicants);

        recyclerView = findViewById(R.id.recyclerViewApplicants);
        dbHelper = new DBHelper(this);

        jobId = getIntent().getIntExtra("job_id", -1);

        if (jobId == -1) {
            Toast.makeText(this, "ไม่พบงาน", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        loadApplicants();
    }

    private void loadApplicants() {
        List<Application> applicants = dbHelper.getApplicantsForJob(jobId);
        ApplicantAdapter adapter = new ApplicantAdapter(this, applicants, dbHelper);
        recyclerView.setAdapter(adapter);
    }
}
