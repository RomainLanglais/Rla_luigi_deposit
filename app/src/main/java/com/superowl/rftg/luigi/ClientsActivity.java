package com.superowl.rftg.luigi;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.superowl.rftg.luigi.models.Client;
import java.util.ArrayList;
import java.util.List;

public class ClientsActivity extends AppCompatActivity {

    private ListView listViewClients;
    private Button btnAddClient;
    private TextView textViewEmpty;
    private List<Client> listeClients;
    private ArrayAdapter<Client> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_clients);

        // Initialisation des vues
        listViewClients = findViewById(R.id.listViewClients);
        btnAddClient = findViewById(R.id.btnAddClient);
        textViewEmpty = findViewById(R.id.textViewEmpty);

        // Initialiser la liste des clients (données de test)
        chargerClients();

        // Configuration de l'adaptateur
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                listeClients);
        listViewClients.setAdapter(adapter);

        // Gestion du clic sur un client
        listViewClients.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Client clientSelectionne = listeClients.get(position);
                afficherDetailsClient(clientSelectionne);
            }
        });

        // Bouton ajouter client
        btnAddClient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ClientsActivity.this,
                        "Fonctionnalité à implémenter : Ajout de client",
                        Toast.LENGTH_SHORT).show();
                // TODO: Implémenter l'ajout de client
            }
        });

        // Vérifier si la liste est vide
        verifierListeVide();
    }

    private void chargerClients() {
        // Données de test - À remplacer par des appels au WebService Toad
        listeClients = new ArrayList<>();
        listeClients.add(new Client(1, "Brown", "Emmett", "doc.brown@backtofuture.com"));
        listeClients.add(new Client(2, "McFly", "Marty", "marty.mcfly@backtofuture.com"));
        listeClients.add(new Client(3, "Tannen", "Biff", "biff.tannen@backtofuture.com"));
        listeClients.add(new Client(4, "Parker", "Jennifer", "jennifer.parker@backtofuture.com"));
        listeClients.add(new Client(5, "Strickland", "Gerald", "strickland@backtofuture.com"));
    }

    private void afficherDetailsClient(Client client) {
        String message = "Client sélectionné :\n" +
                "Nom : " + client.getNom() + "\n" +
                "Prénom : " + client.getPrenom() + "\n" +
                "Email : " + client.getEmail();

        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }

    private void verifierListeVide() {
        if (listeClients.isEmpty()) {
            textViewEmpty.setVisibility(View.VISIBLE);
            listViewClients.setVisibility(View.GONE);
        } else {
            textViewEmpty.setVisibility(View.GONE);
            listViewClients.setVisibility(View.VISIBLE);
        }
    }
}