package com.example.animalcenter;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;

public class MainMenu extends AppCompatActivity {

    private ImageButton clientesBtn;
    private ImageButton mascotasBtn;
    private ImageButton citasBtn;
    private ImageButton logoutBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_menu);

        // Vinculacion de los elementos de la interfaz
        clientesBtn = findViewById(R.id.clientesBtn);
        mascotasBtn = findViewById(R.id.mascotasBtn);
        citasBtn = findViewById(R.id.citasBtn);
        logoutBtn = findViewById(R.id.logoutBtn);

        // listeners para los botones
        clientesBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainMenu.this, ClientesMenuActivity.class);
                startActivity(intent);
            }
        });

        logoutBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Lógica para cerrar la sesión y volver a la pantalla de login
                navigateToLoginActivity();
            }
        });
    }

    private void navigateToLoginActivity() {
        Intent intent = new Intent(MainMenu.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }


}