package com.example.animalcenter;

import android.content.Intent;
import android.os.Bundle;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText usuarioEditText;
    private EditText contrasenaEditText;
    private Button loginButton;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper = new DatabaseHelper(this);

        usuarioEditText = findViewById(R.id.usuarioEditText);
        contrasenaEditText = findViewById(R.id.contrasenaEditText);
        loginButton = findViewById(R.id.inicioButton);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String usuario = usuarioEditText.getText().toString().trim();
                String contrasena = contrasenaEditText.getText().toString().trim();

                if (usuario.isEmpty() || contrasena.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Por favor, complete todos los campos.", Toast.LENGTH_SHORT).show();
                } else {
                    // Authenticate against the local database
                    if (authenticateUser(usuario, contrasena)) {
                        Toast.makeText(LoginActivity.this, "Login exitoso!", Toast.LENGTH_SHORT).show();
                        // Navigate to the next screen
                        navigateToMainActivity();
                    } else {
                        Toast.makeText(LoginActivity.this, "Login fallido. Usuario o contraseña incorrectos.", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }

    private boolean authenticateUser(String username, String password) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();


        String[] columns = {DatabaseHelper.COLUMN_ID};


        String selection = DatabaseHelper.COLUMN_USERNAME + " = ?" + " AND " + DatabaseHelper.COLUMN_PASSWORD + " = ?";
        String[] selectionArgs = {username, password};


        Cursor cursor = db.query(
                DatabaseHelper.TABLE_USUARIOS,
                columns,
                selection,
                selectionArgs,
                null,
                null,
                null
        );

        int count = cursor.getCount();
        cursor.close();

        return count > 0;
    }

    private void navigateToMainActivity() {
        Intent intent = new Intent(LoginActivity.this, MainMenu.class);
        startActivity(intent);
        finish();
    }
}