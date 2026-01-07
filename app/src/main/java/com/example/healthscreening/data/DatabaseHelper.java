package com.example.healthscreening.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "health_screening.db";
    public static final int DB_VERSION = 1;

    public static final String TABLE_STUDENTS = "students";
    public static final String TABLE_SCREENINGS = "screenings";
    public static final String TABLE_REFERRALS = "referrals";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createStudents = "CREATE TABLE " + TABLE_STUDENTS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "student_id TEXT UNIQUE, " +
                "name TEXT, " +
                "class_name TEXT, " +
                "gender TEXT );";

        String createScreenings = "CREATE TABLE " + TABLE_SCREENINGS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "student_id TEXT, " +
                "height REAL, " +
                "weight REAL, " +
                "vision_left TEXT, " +
                "vision_right TEXT, " +
                "hygiene_status TEXT, " +
                "deworming_status TEXT, " +
                "observations TEXT, " +
                "created_at INTEGER );";

        String createReferrals = "CREATE TABLE " + TABLE_REFERRALS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "student_id TEXT, " +
                "student_name TEXT, " +
                "referral_type TEXT, " +
                "notes TEXT, " +
                "status TEXT, " +
                "created_at INTEGER );";

        db.execSQL(createStudents);
        db.execSQL(createScreenings);
        db.execSQL(createReferrals);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REFERRALS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SCREENINGS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_STUDENTS);
        onCreate(db);
    }
}
