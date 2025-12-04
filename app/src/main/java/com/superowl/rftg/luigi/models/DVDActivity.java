package com.superowl.rftg.luigi;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.superowl.rftg.luigi.models.DVD;
import java.util.ArrayList;
import java.util.List;

public class DVDActivity extends AppCompatActivity {

    private ListView listViewDVD;
    private EditText editTextSearch;
    private TextView textViewEmpty;
    private List<DVD> listeDVD;
    private List<DVD> listeDVDFiltered;
    private ArrayAdapter<DVD> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dvd);

        // Initialisation des vues
        listViewDVD = findViewById(R.id.listViewDVD);
        editTextSearch = findViewById(R.id.editTextSearch);
        textViewEmpty = findViewById(R.id.textViewEmpty);

        // Charger la liste des DVD
        chargerDVD();

        // Configuration de l'adaptateur
        listeDVDFiltered = new ArrayList<>(listeDVD);
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                listeDVDFiltered);
        listViewDVD.setAdapter(adapter);

        // Gestion du clic sur un DVD
        listViewDVD.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                DVD dvdSelectionne = listeDVDFiltered.get(position);
                afficherDetailsDVD(dvdSelectionne);
            }
        });

        // Gestion de la recherche
        editTextSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filtrerDVD(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        verifierListeVide();
    }

    private void chargerDVD() {
        // Données de test - À remplacer par des appels au WebService Toad
        listeDVD = new ArrayList<>();
        listeDVD.add(new DVD(1, "Retour vers le Futur", 1985, "Science-Fiction"));
        listeDVD.add(new DVD(2, "Retour vers le Futur 2", 1989, "Science-Fiction"));
        listeDVD.add(new DVD(3, "Retour vers le Futur 3", 1990, "Science-Fiction"));
        listeDVD.add(new DVD(4, "Jurassic Park", 1993, "Aventure"));
        listeDVD.add(new DVD(5, "E.T. l'extra-terrestre", 1982, "Science-Fiction"));
        listeDVD.add(new DVD(6, "Indiana Jones", 1981, "Aventure"));
        listeDVD.add(new DVD(7, "Star Wars IV", 1977, "Science-Fiction"));
        listeDVD.add(new DVD(8, "Le Roi Lion", 1994, "Animation"));
        listeDVD.add(new DVD(9, "Toy Story", 1995, "Animation"));
        listeDVD.add(new DVD(10, "Matrix", 1999, "Science-Fiction"));
    }

    private void filtrerDVD(String recherche) {
        listeDVDFiltered.clear();

        if (recherche.isEmpty()) {
            listeDVDFiltered.addAll(listeDVD);
        } else {
            String rechercheLower = recherche.toLowerCase();
            for (DVD dvd : listeDVD) {
                if (dvd.getTitre().toLowerCase().contains(rechercheLower) ||
                        dvd.getGenre().toLowerCase().contains(rechercheLower)) {
                    listeDVDFiltered.add(dvd);
                }
            }
        }

        adapter.notifyDataSetChanged();
        verifierListeVide();
    }

    private void afficherDetailsDVD(DVD dvd) {
        String message = "DVD sélectionné :\n" +
                "Titre : " + dvd.getTitre() + "\n" +
                "Année : " + dvd.getAnnee() + "\n" +
                "Genre : " + dvd.getGenre() + "\n" +
                "Disponible : " + (dvd.isDisponible() ? "Oui" : "Non");

        Toast.makeText(this, message, Toast.LENGTH_LONG).show();

        // TODO: Ajouter un bouton pour louer le DVD
    }

    private void verifierListeVide() {
        if (listeDVDFiltered.isEmpty()) {
            textViewEmpty.setVisibility(View.VISIBLE);
            listViewDVD.setVisibility(View.GONE);
        } else {
            textViewEmpty.setVisibility(View.GONE);
            listViewDVD.setVisibility(View.VISIBLE);
        }
    }
}