package com.superowl.rftg.luigi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnClients;
    private Button btnDVD;
    private Button btnCommandes;
    private Button btnQuitter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation des boutons
        btnClients = findViewById(R.id.btnClients);
        btnDVD = findViewById(R.id.btnDVD);
        btnCommandes = findViewById(R.id.btnCommandes);
        btnQuitter = findViewById(R.id.btnQuitter);

        // Bouton Clients
        btnClients.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ClientsActivity.class);
                startActivity(intent);
            }
        });

        // Bouton DVD
        btnDVD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, DVDActivity.class);
                startActivity(intent);
            }
        });

        // Bouton Commandes
        btnCommandes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CommandesActivity.class);
                startActivity(intent);
            }
        });

        // Bouton Quitter
        btnQuitter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Message de confirmation
                Toast.makeText(MainActivity.this,
                        "Au revoir ! Merci d'avoir utilisé Luigi",
                        Toast.LENGTH_SHORT).show();

                // Fermer l'application après un court délai
                new android.os.Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        finish();
                    }
                }, 1000);
            }
        });

        // Message de bienvenue
        Toast.makeText(this, "Bienvenue sur Luigi - RFTG", Toast.LENGTH_SHORT).show();
    }
}