package com.example.jobnextu.adapters;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.example.jobnextu.R;
import com.example.jobnextu.database.DBHelper;
import com.example.jobnextu.models.Application;
import com.example.jobnextu.models.User;

import java.util.List;

public class ApplicantAdapter extends RecyclerView.Adapter<ApplicantAdapter.ApplicantViewHolder> {

    Context context;
    List<Application> applicants;
    DBHelper dbHelper;

    public ApplicantAdapter(Context context, List<Application> applicants, DBHelper dbHelper) {
        this.context = context;
        this.applicants = applicants;
        this.dbHelper = dbHelper;
    }

    @Override
    public ApplicantViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ApplicantViewHolder(LayoutInflater.from(context).inflate(R.layout.item_applicant, parent, false));
    }

    @Override
    public void onBindViewHolder(ApplicantViewHolder holder, int position) {
        Application app = applicants.get(position);
        User student = dbHelper.getUserById(app.getStudentId());

        holder.tvName.setText("👤 " + student.getName());
        holder.tvStatus.setText("สถานะ: " + app.getStatus());

        if (app.getStatus().equals("pending")) {
            holder.btnAccept.setEnabled(true);
            holder.btnReject.setEnabled(true);
        } else {
            holder.btnAccept.setEnabled(false);
            holder.btnReject.setEnabled(false);
        }

        holder.btnAccept.setOnClickListener(v -> {
            boolean updated = dbHelper.updateApplicationStatus(app.getAppId(), "accepted");
            if (updated) {
                Toast.makeText(context, "รับเข้าทำงานแล้ว", Toast.LENGTH_SHORT).show();
                app.setStatus("accepted");
                notifyItemChanged(position);
            }
        });

        holder.btnReject.setOnClickListener(v -> {
            boolean updated = dbHelper.updateApplicationStatus(app.getAppId(), "rejected");
            if (updated) {
                Toast.makeText(context, "ปฏิเสธผู้สมัครแล้ว", Toast.LENGTH_SHORT).show();
                app.setStatus("rejected");
                notifyItemChanged(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return applicants.size();
    }

    static class ApplicantViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvStatus;
        Button btnAccept, btnReject;

        public ApplicantViewHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvApplicantName);
            tvStatus = itemView.findViewById(R.id.tvApplicantStatus);
            btnAccept = itemView.findViewById(R.id.btnAccept);
            btnReject = itemView.findViewById(R.id.btnReject);
        }
    }
}
