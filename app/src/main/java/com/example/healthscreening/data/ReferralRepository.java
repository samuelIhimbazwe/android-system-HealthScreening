package com.example.healthscreening.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class ReferralRepository {

    private final DatabaseHelper dbHelper;

    public ReferralRepository(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public long insertReferral(String studentId,
                               String studentName,
                               String type,
                               String notes) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("student_id", studentId);
        cv.put("student_name", studentName);
        cv.put("referral_type", type);
        cv.put("notes", notes);
        cv.put("status", "Pending");
        cv.put("created_at", System.currentTimeMillis());
        return db.insert(DatabaseHelper.TABLE_REFERRALS, null, cv);
    }

    public List<Referral> getReferrals(String statusFilter) {
        List<Referral> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String selection = null;
        String[] selectionArgs = null;
        if (statusFilter != null && !statusFilter.equalsIgnoreCase("All")) {
            selection = "status = ?";
            selectionArgs = new String[]{statusFilter};
        }

        Cursor c = db.query(DatabaseHelper.TABLE_REFERRALS,
                null,
                selection,
                selectionArgs,
                null,
                null,
                "created_at DESC");

        while (c.moveToNext()) {
            Referral r = new Referral();
            r.id = c.getLong(c.getColumnIndexOrThrow("id"));
            r.studentId = c.getString(c.getColumnIndexOrThrow("student_id"));
            r.studentName = c.getString(c.getColumnIndexOrThrow("student_name"));
            r.referralType = c.getString(c.getColumnIndexOrThrow("referral_type"));
            r.notes = c.getString(c.getColumnIndexOrThrow("notes"));
            r.status = c.getString(c.getColumnIndexOrThrow("status"));
            r.createdAt = c.getLong(c.getColumnIndexOrThrow("created_at"));
            list.add(r);
        }
        c.close();
        return list;
    }

    public void markCompleted(long id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("status", "Completed");
        db.update(DatabaseHelper.TABLE_REFERRALS, cv, "id = ?", new String[]{String.valueOf(id)});
    }

    public int getTotalReferrals() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + DatabaseHelper.TABLE_REFERRALS, null);
        int count = 0;
        if (c.moveToFirst()) count = c.getInt(0);
        c.close();
        return count;
    }

    public int getReferralCountByStatus(String status) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT COUNT(*) FROM " + DatabaseHelper.TABLE_REFERRALS +
                        " WHERE status = ?",
                new String[]{status});
        int count = 0;
        if (c.moveToFirst()) count = c.getInt(0);
        c.close();
        return count;
    }
}
