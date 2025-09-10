package com.example.animalcenter;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BuscarClienteActivity extends AppCompatActivity {

    private ImageButton backBtn;
    private EditText searchIdEditText;
    private Button searchButton;
    private TextView clientInfoTextView;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buscar_cliente);

        dbHelper = new DatabaseHelper(this);

        // Interfaz a los elementos boton regresar, boton buscar y el campo de texto infocliente
        backBtn = findViewById(R.id.backBtn);
        searchIdEditText = findViewById(R.id.searchIdEditText);
        searchButton = findViewById(R.id.searchButton);
        clientInfoTextView = findViewById(R.id.clientInfoTextView);

        // evento del boton regresar
        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    //evento del boton buscar cliente
        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                searchClient();
            }
        });
    }
    //en el campo de buscar cliente se consulta la base de datos y se traen los elementos
    //en un texto sencillo
    private void searchClient() {
        String searchId = searchIdEditText.getText().toString().trim();

        if (searchId.isEmpty()) {
            Toast.makeText(this, "Por favor, ingrese una cédula.", Toast.LENGTH_SHORT).show();
            return;
        }

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String[] projection = {
                DatabaseHelper.COLUMN_ID_CLIENTE,
                DatabaseHelper.COLUMN_CEDULA,
                DatabaseHelper.COLUMN_NOMBRE,
                DatabaseHelper.COLUMN_TELEFONO,
                DatabaseHelper.COLUMN_CIUDAD,
                DatabaseHelper.COLUMN_DIRECCION
        };

        String selection = DatabaseHelper.COLUMN_CEDULA + " = ?";
        String[] selectionArgs = { searchId };

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_CLIENTES,
                projection,
                selection,
                selectionArgs,
                null,
                null,
                null
        );

        if (cursor.moveToFirst()) {
            // Client found, display their information
            long id = cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ID_CLIENTE));
            String cedula = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_CEDULA));
            String nombre = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_NOMBRE));
            String telefono = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TELEFONO));
            String ciudad = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_CIUDAD));
            String direccion = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_DIRECCION));

            String clientInfo = "ID: " + id + "\n" +
                    "Cédula: " + cedula + "\n" +
                    "Nombre: " + nombre + "\n" +
                    "Teléfono: " + telefono + "\n" +
                    "Ciudad: " + ciudad + "\n" +
                    "Dirección: " + direccion;
            clientInfoTextView.setText(clientInfo);
        } else {
            // Si el cliente no existe arroja el mensaje
            clientInfoTextView.setText("No se ha encontrado cliente con la cédula ingresada.");
        }

        cursor.close();
        db.close();
    }
}