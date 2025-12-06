package com.example.farmtrack.data.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "farm.db";
    public static final int DATABASE_VERSION = 2;

    // --- Table Animals ---
    public static final String TABLE_ANIMALS = "animals";

    public static final String A_ID = "id";
    public static final String A_NAME = "name";
    public static final String A_SPECIES = "species";
    public static final String A_AGE = "age";
    public static final String A_WEIGHT = "weight";
    public static final String A_STATUS = "status";
    public static final String A_DATE = "date_added";

    // --- Table Health Records ---
    public static final String TABLE_HEALTH = "health_records";

    public static final String H_ID = "id";
    public static final String H_ANIMAL_ID = "animal_id";
    public static final String H_TITLE = "title";
    public static final String H_DATE = "date";
    public static final String H_DETAILS = "details";


    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // ✔ Table Animals complétée
        db.execSQL("CREATE TABLE " + TABLE_ANIMALS + " (" +
                A_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                A_NAME + " TEXT NOT NULL," +
                A_SPECIES + " TEXT NOT NULL," +
                A_AGE + " INTEGER," +
                A_WEIGHT + " REAL," +
                A_STATUS + " TEXT," +
                A_DATE + " TEXT" +
                ")");

        // ✔ Table Health Records
        db.execSQL("CREATE TABLE " + TABLE_HEALTH + " (" +
                H_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                H_ANIMAL_ID + " INTEGER," +
                H_TITLE + " TEXT NOT NULL," +
                H_DATE + " TEXT," +
                H_DETAILS + " TEXT," +
                "FOREIGN KEY(" + H_ANIMAL_ID + ") REFERENCES " + TABLE_ANIMALS + "(" + A_ID + ")" +
                ")");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HEALTH);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ANIMALS);
        onCreate(db);
    }
}
