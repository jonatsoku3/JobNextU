package com.example.jobnextu.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.graphics.Color;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.jobnextu.R;
import com.example.jobnextu.models.Application;
import com.example.jobnextu.models.Job;

import java.util.List;

public class ApplicationAdapter extends RecyclerView.Adapter<ApplicationAdapter.ViewHolder> {

    private final Context context;
    private final List<Application> applications;
    private final List<Job> jobs;

    public ApplicationAdapter(Context context, List<Application> applications, List<Job> jobs) {
        this.context = context;
        this.applications = applications;
        this.jobs = jobs;
    }

    @NonNull
    @Override
    public ApplicationAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_application, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ApplicationAdapter.ViewHolder holder, int position) {
        Application app = applications.get(position);
        Job job = jobs.get(position);

        holder.tvJobTitle.setText("🔹 " + job.getTitle());
        holder.tvStatus.setText("สถานะ: " + app.getStatus());

        switch (app.getStatus()) {
            case "accepted":
                holder.tvStatus.setTextColor(Color.parseColor("#4CAF50")); // เขียว
                break;
            case "rejected":
                holder.tvStatus.setTextColor(Color.parseColor("#F44336")); // แดง
                break;
            default:
                holder.tvStatus.setTextColor(Color.GRAY); // รอดำเนินการ
                break;
        }
    }

    @Override
    public int getItemCount() {
        return applications.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvJobTitle, tvStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvJobTitle = itemView.findViewById(R.id.tvJobTitle);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}
