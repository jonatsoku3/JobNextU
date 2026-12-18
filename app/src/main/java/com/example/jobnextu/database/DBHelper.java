package com.example.jobnextu.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.jobnextu.models.Application;
import com.example.jobnextu.models.Job;
import com.example.jobnextu.models.User;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "jobnextu.db";
    private static final int DB_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users (user_id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT, password TEXT, name TEXT)");
        db.execSQL("CREATE TABLE jobs (job_id INTEGER PRIMARY KEY AUTOINCREMENT, owner_id INTEGER, title TEXT, description TEXT, salary TEXT, location TEXT, created_at TEXT)");
        db.execSQL("CREATE TABLE applications (app_id INTEGER PRIMARY KEY AUTOINCREMENT, job_id INTEGER, student_id INTEGER, status TEXT, applied_at TEXT)");
        // ✅ เพิ่มบัญชีผู้ใช้ตัวอย่าง
        db.execSQL("INSERT INTO users (username, password, name) VALUES ('student1', '1234', 'Student One')");
        db.execSQL("INSERT INTO users (username, password, name) VALUES ('student2', '1234', 'Student Two')");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Optional: handle upgrade
    }

    // ✅ CHECK USER LOGIN
    public int checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT user_id FROM users WHERE username = ? AND password = ?", new String[]{username, password});
        int userId = -1;
        if (cursor.moveToFirst()) {
            userId = cursor.getInt(cursor.getColumnIndexOrThrow("user_id"));
        }
        cursor.close();
        return userId;
    }

    // ✅ ADD JOB
    public long addJob(Job job) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("owner_id", job.getOwnerId());
        cv.put("title", job.getTitle());
        cv.put("description", job.getDescription());
        cv.put("salary", job.getSalary());
        cv.put("location", job.getLocation());
        cv.put("created_at", job.getCreatedAt());
        return db.insert("jobs", null, cv);
    }

    // ✅ GET ALL JOBS
    public List<Job> getAllJobs() {
        List<Job> jobs = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM jobs ORDER BY created_at DESC", null);
        while (cursor.moveToNext()) {
            jobs.add(new Job(
                    cursor.getInt(0),
                    cursor.getInt(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5),
                    cursor.getString(6)
            ));
        }
        cursor.close();
        return jobs;
    }

    // ✅ GET JOBS BY OWNER
    public List<Job> getJobsByOwner(int ownerId) {
        List<Job> jobs = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM jobs WHERE owner_id = ?", new String[]{String.valueOf(ownerId)});
        while (cursor.moveToNext()) {
            jobs.add(new Job(
                    cursor.getInt(0),
                    cursor.getInt(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5),
                    cursor.getString(6)
            ));
        }
        cursor.close();
        return jobs;
    }
    public boolean hasApplied(int jobId, int studentId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT app_id FROM applications WHERE job_id = ? AND student_id = ?",
                new String[]{String.valueOf(jobId), String.valueOf(studentId)}
        );
        boolean exists = cursor.moveToFirst();
        cursor.close();
        return exists;
    }

    // ✅ GET JOB BY ID
    public Job getJobById(int jobId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM jobs WHERE job_id = ?", new String[]{String.valueOf(jobId)});

        if (cursor.moveToFirst()) {
            Job job = new Job(
                    cursor.getInt(cursor.getColumnIndexOrThrow("job_id")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("owner_id")),
                    cursor.getString(cursor.getColumnIndexOrThrow("title")),
                    cursor.getString(cursor.getColumnIndexOrThrow("description")),
                    cursor.getString(cursor.getColumnIndexOrThrow("salary")),
                    cursor.getString(cursor.getColumnIndexOrThrow("location")),
                    cursor.getString(cursor.getColumnIndexOrThrow("created_at"))
            );
            cursor.close();
            return job;
        }

        cursor.close();
        return null;
    }

    // ✅ APPLY TO JOB
    public boolean applyJob(int jobId, int studentId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("job_id", jobId);
        cv.put("student_id", studentId);
        cv.put("status", "pending");
        cv.put("applied_at", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date()));
        long result = db.insert("applications", null, cv);
        return result != -1;
    }

    // ✅ GET APPLICATIONS FOR JOB
    public List<Application> getApplicantsForJob(int jobId) {
        List<Application> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM applications WHERE job_id = ?", new String[]{String.valueOf(jobId)});
        while (cursor.moveToNext()) {
            list.add(new Application(
                    cursor.getInt(0),
                    cursor.getInt(1),
                    cursor.getInt(2),
                    cursor.getString(3),
                    cursor.getString(4)
            ));
        }
        cursor.close();
        return list;
    }

    // ✅ UPDATE APPLICATION STATUS
    public boolean updateApplicationStatus(int appId, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("status", status);
        int result = db.update("applications", cv, "app_id = ?", new String[]{String.valueOf(appId)});
        return result > 0;
    }

    // ✅ GET USER INFO
    public User getUserById(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users WHERE user_id = ?", new String[]{String.valueOf(userId)});
        if (cursor.moveToFirst()) {
            User user = new User(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3)
            );
            cursor.close();
            return user;
        }
        cursor.close();
        return null;
    }

    // ✅ GET MY APPLICATIONS
    public List<Application> getMyApplications(int studentId) {
        List<Application> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM applications WHERE student_id = ?", new String[]{String.valueOf(studentId)});
        while (cursor.moveToNext()) {
            list.add(new Application(
                    cursor.getInt(0),
                    cursor.getInt(1),
                    cursor.getInt(2),
                    cursor.getString(3),
                    cursor.getString(4)
            ));
        }
        cursor.close();
        return list;
    }
}
