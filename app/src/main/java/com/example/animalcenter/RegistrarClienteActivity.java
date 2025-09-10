package com.example.animalcenter; // Reemplaza con tu paquete

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegistrarClienteActivity extends AppCompatActivity {

    private ImageButton backBtn;
    private EditText cedulaEditText, nombreEditText, telefonoEditText, ciudadEditText, direccionEditText;
    private Button guardarBtn, cancelarBtn;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrar_cliente);

        dbHelper = new DatabaseHelper(this);

        // se colocan los elementos en la interfaz
        backBtn = findViewById(R.id.backBtn);
        cedulaEditText = findViewById(R.id.cedulaEditText);
        nombreEditText = findViewById(R.id.nombreEditText);
        telefonoEditText = findViewById(R.id.telefonoEditText);
        ciudadEditText = findViewById(R.id.ciudadEditText);
        direccionEditText = findViewById(R.id.direccionEditText);
        guardarBtn = findViewById(R.id.guardarBtn);
        cancelarBtn = findViewById(R.id.cancelarBtn);

        // Manejo de eventos con listener
        guardarBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarCliente();
            }
        });


        cancelarBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void guardarCliente() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();

        // se obtienen los datos del formulario
        long cedula = Long.parseLong(cedulaEditText.getText().toString());
        String nombre = nombreEditText.getText().toString();
        long telefono = Long.parseLong(telefonoEditText.getText().toString());
        String ciudad = ciudadEditText.getText().toString();
        String direccion = direccionEditText.getText().toString();

        // setea los datos en el objeto ContentValues
        values.put(DatabaseHelper.COLUMN_CEDULA, cedula);
        values.put(DatabaseHelper.COLUMN_NOMBRE, nombre);
        values.put(DatabaseHelper.COLUMN_TELEFONO, telefono);
        values.put(DatabaseHelper.COLUMN_CIUDAD, ciudad);
        values.put(DatabaseHelper.COLUMN_DIRECCION, direccion);

        // se inserta el nuevo cliente la base de datos
        long newRowId = db.insert(DatabaseHelper.TABLE_CLIENTES, null, values);

        if (newRowId != -1) {
            Toast.makeText(this, "Cliente guardado con ID: " + newRowId, Toast.LENGTH_SHORT).show();
            // Opcional: limpiar los campos o cerrar la actividad
            finish();
        } else {
            Toast.makeText(this, "Error al guardar cliente.", Toast.LENGTH_SHORT).show();
        }
        db.close();
    }
}