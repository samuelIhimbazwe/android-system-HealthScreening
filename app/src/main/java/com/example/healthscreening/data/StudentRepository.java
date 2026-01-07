package com.example.healthscreening.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class StudentRepository {

    private final DatabaseHelper dbHelper;

    public StudentRepository(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public boolean insertStudentIfNotExists(String studentId, String name,
                                            String className, String gender) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        Cursor c = db.query(DatabaseHelper.TABLE_STUDENTS,
                new String[]{"student_id"},
                "student_id=?",
                new String[]{studentId},
                null, null, null);
        boolean exists = c.moveToFirst();
        c.close();
        if (exists) return false;

        ContentValues values = new ContentValues();
        values.put("student_id", studentId);
        values.put("name", name);
        values.put("class_name", className);
        values.put("gender", gender);
        db.insert(DatabaseHelper.TABLE_STUDENTS, null, values);
        return true;
    }

    public List<String> getAllStudentNames() {
        List<String> result = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.query(DatabaseHelper.TABLE_STUDENTS,
                new String[]{"name"},
                null, null, null, null, "name ASC");
        while (c.moveToNext()) {
            result.add(c.getString(0));
        }
        c.close();
        return result;
    }

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.query(DatabaseHelper.TABLE_STUDENTS,
                new String[]{"id", "student_id", "name", "class_name", "gender"},
                null, null, null, null, "name ASC");
        while (c.moveToNext()) {
            Student s = new Student();
            s.id = c.getLong(0);
            s.studentId = c.getString(1);
            s.name = c.getString(2);
            s.className = c.getString(3);
            s.gender = c.getString(4);
            list.add(s);
        }
        c.close();
        return list;
    }

    public Student getStudentByStudentId(String studentId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.query(DatabaseHelper.TABLE_STUDENTS,
                new String[]{"id", "student_id", "name", "class_name", "gender"},
                "student_id = ?",
                new String[]{studentId},
                null, null, null);
        Student s = null;
        if (c.moveToFirst()) {
            s = new Student();
            s.id = c.getLong(0);
            s.studentId = c.getString(1);
            s.name = c.getString(2);
            s.className = c.getString(3);
            s.gender = c.getString(4);
        }
        c.close();
        return s;
    }

    public int getTotalStudents() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + DatabaseHelper.TABLE_STUDENTS, null);
        int count = 0;
        if (c.moveToFirst()) count = c.getInt(0);
        c.close();
        return count;
    }

    public int getTotalScreenings() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + DatabaseHelper.TABLE_SCREENINGS, null);
        int count = 0;
        if (c.moveToFirst()) count = c.getInt(0);
        c.close();
        return count;
    }

    public int getScreeningCountBetween(long startMillis, long endMillis) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT COUNT(*) FROM " + DatabaseHelper.TABLE_SCREENINGS +
                        " WHERE created_at BETWEEN ? AND ?",
                new String[]{String.valueOf(startMillis), String.valueOf(endMillis)});
        int count = 0;
        if (c.moveToFirst()) count = c.getInt(0);
        c.close();
        return count;
    }

    public int[] getScreeningsPerDayLastNDays(int days) {
        int[] result = new int[days];
        long now = System.currentTimeMillis();
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(now);
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 999);

        for (int i = days - 1; i >= 0; i--) {
            long dayEnd = cal.getTimeInMillis();
            cal.add(Calendar.DAY_OF_MONTH, -1);
            long dayStart = cal.getTimeInMillis();
            int count = getScreeningCountBetween(dayStart, dayEnd);
            result[i] = count;
        }
        return result;
    }

    public List<StudentScreeningRow> getScreeningsForPeriod(
            long startMillis,
            long endMillis,
            String classFilter,
            String genderFilter
    ) {
        List<StudentScreeningRow> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT s.student_id, st.name, st.class_name, st.gender, ")
           .append("s.height, s.weight, s.vision_left, s.vision_right, ")
           .append("s.hygiene_status, s.deworming_status, s.observations, s.created_at ")
           .append("FROM ").append(DatabaseHelper.TABLE_SCREENINGS).append(" s ")
           .append("JOIN ").append(DatabaseHelper.TABLE_STUDENTS).append(" st ")
           .append("ON s.student_id = st.student_id ")
           .append("WHERE s.created_at BETWEEN ? AND ? ");

        List<String> args = new ArrayList<>();
        args.add(String.valueOf(startMillis));
        args.add(String.valueOf(endMillis));

        if (classFilter != null && !classFilter.isEmpty()) {
            sql.append("AND st.class_name = ? ");
            args.add(classFilter);
        }
        if (genderFilter != null && !genderFilter.isEmpty()) {
            sql.append("AND st.gender = ? ");
            args.add(genderFilter);
        }

        Cursor c = db.rawQuery(sql.toString(), args.toArray(new String[0]));
        while (c.moveToNext()) {
            StudentScreeningRow row = new StudentScreeningRow();
            int i = 0;
            row.studentId = c.getString(i++);
            row.name = c.getString(i++);
            row.className = c.getString(i++);
            row.gender = c.getString(i++);
            row.height = c.getDouble(i++);
            row.weight = c.getDouble(i++);
            row.visionLeft = c.getString(i++);
            row.visionRight = c.getString(i++);
            row.hygieneStatus = c.getString(i++);
            row.dewormingStatus = c.getString(i++);
            row.observations = c.getString(i++);
            row.createdAt = c.getLong(i++);
            list.add(row);
        }
        c.close();
        return list;
    }

    public List<StudentScreeningRow> getScreeningsForStudent(String studentId) {
        List<StudentScreeningRow> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String sql = "SELECT s.student_id, st.name, st.class_name, st.gender, " +
                "s.height, s.weight, s.vision_left, s.vision_right, " +
                "s.hygiene_status, s.deworming_status, s.observations, s.created_at " +
                "FROM " + DatabaseHelper.TABLE_SCREENINGS + " s " +
                "JOIN " + DatabaseHelper.TABLE_STUDENTS + " st " +
                "ON s.student_id = st.student_id " +
                "WHERE s.student_id = ? " +
                "ORDER BY s.created_at DESC";

        Cursor c = db.rawQuery(sql, new String[]{studentId});
        while (c.moveToNext()) {
            StudentScreeningRow row = new StudentScreeningRow();
            int i = 0;
            row.studentId = c.getString(i++);
            row.name = c.getString(i++);
            row.className = c.getString(i++);
            row.gender = c.getString(i++);
            row.height = c.getDouble(i++);
            row.weight = c.getDouble(i++);
            row.visionLeft = c.getString(i++);
            row.visionRight = c.getString(i++);
            row.hygieneStatus = c.getString(i++);
            row.dewormingStatus = c.getString(i++);
            row.observations = c.getString(i++);
            row.createdAt = c.getLong(i++);
            list.add(row);
        }
        c.close();
        return list;
    }
}
