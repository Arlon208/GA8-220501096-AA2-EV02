package com.example.animalcenter;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "veterinaria.db";
    private static final int DATABASE_VERSION = 1;

    // --- Tabla for 'usuarios' ---
    public static final String TABLE_USUARIOS = "usuarios";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_USERNAME = "username";
    public static final String COLUMN_PASSWORD = "password";

    // SQL statement to create the 'usuarios' table
    private static final String CREATE_TABLE_USUARIOS = "CREATE TABLE " + TABLE_USUARIOS + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_USERNAME + " TEXT NOT NULL UNIQUE,"
            + COLUMN_PASSWORD + " TEXT NOT NULL"
            + ");";

    // --- Tabla para 'clientes' ---
    public static final String TABLE_CLIENTES = "clientes";
    public static final String COLUMN_ID_CLIENTE = "id_cliente";
    public static final String COLUMN_CEDULA = "cedula";
    public static final String COLUMN_NOMBRE = "nombre";
    public static final String COLUMN_TELEFONO = "telefono";
    public static final String COLUMN_CIUDAD = "ciudad";
    public static final String COLUMN_DIRECCION = "direccion";

    // SQL statement to create the 'clientes' table
    private static final String CREATE_TABLE_CLIENTES = "CREATE TABLE " + TABLE_CLIENTES + "("
            + COLUMN_ID_CLIENTE + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_CEDULA + " INTEGER NOT NULL UNIQUE,"
            + COLUMN_NOMBRE + " TEXT NOT NULL,"
            + COLUMN_TELEFONO + " INTEGER,"
            + COLUMN_CIUDAD + " TEXT,"
            + COLUMN_DIRECCION + " TEXT"
            + ");";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create both tables at once
        db.execSQL(CREATE_TABLE_USUARIOS);
        db.execSQL(CREATE_TABLE_CLIENTES);

        // Add a default user for testing
        db.execSQL("INSERT INTO " + TABLE_USUARIOS + " (" + COLUMN_USERNAME + ", " + COLUMN_PASSWORD + ") VALUES ('arlon', 'admin');");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // This is called when the database version changes
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USUARIOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CLIENTES);
        onCreate(db);
    }
}