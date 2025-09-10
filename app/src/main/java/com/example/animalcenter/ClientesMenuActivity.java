package com.example.animalcenter; // Reemplaza con el nombre de tu paquete

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class ClientesMenuActivity extends AppCompatActivity {

    private ImageButton backBtn;
    private ImageButton registrarClienteBtn;
    private ImageButton buscarClienteBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_clientes_menu);

        // Vincula los botones del layout con las variables
        backBtn = findViewById(R.id.backBtn);
        registrarClienteBtn = findViewById(R.id.registrarClienteBtn);
        buscarClienteBtn = findViewById(R.id.buscarClienteBtn);

        // eventos (listeners)
        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navegar de vuelta al menú principal
                finish(); // finish() cierra esta actividad y vuelve a la anterior en la pila
            }
        });

        registrarClienteBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //navegacion a la pantalla de "Registrar Cliente"
                Intent intent = new Intent(ClientesMenuActivity.this, RegistrarClienteActivity.class);
                startActivity(intent);
            }
        });

        buscarClienteBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ClientesMenuActivity.this, BuscarClienteActivity.class);
                startActivity(intent);
            }
        });
    }
}