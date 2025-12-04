package com.superowl.rftg.luigi;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.superowl.rftg.luigi.models.Commande;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CommandesActivity extends AppCompatActivity {

    private ListView listViewCommandes;
    private Button btnNewCommande;
    private TextView textViewEmpty;
    private List<Commande> listeCommandes;
    private ArrayAdapter<Commande> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_commandes);

        // Initialisation des vues
        listViewCommandes = findViewById(R.id.listViewCommandes);
        btnNewCommande = findViewById(R.id.btnNewCommande);
        textViewEmpty = findViewById(R.id.textViewEmpty);

        // Charger les commandes
        chargerCommandes();

        // Configuration de l'adaptateur
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                listeCommandes);
        listViewCommandes.setAdapter(adapter);

        // Gestion du clic sur une commande
        listViewCommandes.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Commande commandeSelectionnee = listeCommandes.get(position);
                afficherDetailsCommande(commandeSelectionnee);
            }
        });

        // Gestion du clic long pour supprimer
        listViewCommandes.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                confirmerSuppressionCommande(position);
                return true;
            }
        });

        // Bouton nouvelle commande
        btnNewCommande.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(CommandesActivity.this,
                        "Fonctionnalité à implémenter : Nouvelle commande",
                        Toast.LENGTH_SHORT).show();
                // TODO: Ouvrir un formulaire de création de commande
            }
        });

        verifierListeVide();
    }

    private void chargerCommandes() {
        // Données de test - À remplacer par des appels au WebService Toad
        listeCommandes = new ArrayList<>();

        Commande cmd1 = new Commande(1, 1, 1, new Date(), "EN_COURS");
        cmd1.setNomClient("Emmett Brown");
        cmd1.setTitreDVD("Retour vers le Futur");
        listeCommandes.add(cmd1);

        Commande cmd2 = new Commande(2, 2, 4, new Date(), "EN_COURS");
        cmd2.setNomClient("Marty McFly");
        cmd2.setTitreDVD("Jurassic Park");
        listeCommandes.add(cmd2);

        Commande cmd3 = new Commande(3, 3, 8, new Date(), "TERMINEE");
        cmd3.setNomClient("Biff Tannen");
        cmd3.setTitreDVD("Le Roi Lion");
        listeCommandes.add(cmd3);
    }

    private void afficherDetailsCommande(Commande commande) {
        String message = "Commande #" + commande.getId() + "\n" +
                "Client : " + commande.getNomClient() + "\n" +
                "DVD : " + commande.getTitreDVD() + "\n" +
                "Date : " + commande.getDateLocationFormatee() + "\n" +
                "Statut : " + commande.getStatutAffichage();

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Détails de la commande")
                .setMessage(message)
                .setPositiveButton("Modifier", (dialog, which) -> {
                    Toast.makeText(CommandesActivity.this,
                            "Fonctionnalité à implémenter : Modification",
                            Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Fermer", null)
                .show();
    }

    private void confirmerSuppressionCommande(final int position) {
        Commande commande = listeCommandes.get(position);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Supprimer la commande")
                .setMessage("Voulez-vous vraiment supprimer la commande #" + commande.getId() + " ?")
                .setPositiveButton("Oui", (dialog, which) -> {
                    supprimerCommande(position);
                })
                .setNegativeButton("Non", null)
                .show();
    }

    private void supprimerCommande(int position) {
        Commande commande = listeCommandes.remove(position);
        adapter.notifyDataSetChanged();
        verifierListeVide();

        Toast.makeText(this,
                "Commande #" + commande.getId() + " supprimée",
                Toast.LENGTH_SHORT).show();

        // TODO: Appeler le WebService Toad pour supprimer la commande
    }

    private void verifierListeVide() {
        if (listeCommandes.isEmpty()) {
            textViewEmpty.setVisibility(View.VISIBLE);
            listViewCommandes.setVisibility(View.GONE);
        } else {
            textViewEmpty.setVisibility(View.GONE);
            listViewCommandes.setVisibility(View.VISIBLE);
        }
    }
}