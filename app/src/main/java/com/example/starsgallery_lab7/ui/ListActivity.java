package com.example.starsgallery_lab7.ui;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ShareCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.starsgallery_lab7.R;
import com.example.starsgallery_lab7.adapter.StarAdapter;
import com.example.starsgallery_lab7.service.StarService;

public class ListActivity extends AppCompatActivity {

    private StarAdapter starAdapter; // L'adaptateur pour gérer la liste et le filtrage

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        // 1. Configuration de la Toolbar (Barre d'outils)
        // C'est indispensable pour que le menu de recherche apparaisse
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Stars Gallery Maroc");
        }

        // 2. Initialisation du RecyclerView
        RecyclerView recyclerView = findViewById(R.id.recycle_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 3. Liaison de l'adaptateur avec les données (Service Singleton)
        // Ici, on récupère la liste des stars marocaines
        starAdapter = new StarAdapter(this, StarService.getInstance().findAll());
        recyclerView.setAdapter(starAdapter);
    }

    // --- GESTION DU MENU (RECHERCHE & PARTAGE) ---

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // On charge le fichier XML du menu (menu_main.xml)
        getMenuInflater().inflate(R.menu.menu_main, menu);

        // Configuration de la barre de recherche (SearchView)
        MenuItem searchItem = menu.findItem(R.id.app_bar_search);
        SearchView searchView = (SearchView) searchItem.getActionView();

        // Texte d'aide à l'intérieur de la barre de recherche
        searchView.setQueryHint("Chercher un nom...");

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                // Action quand on appuie sur "Entrée"
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                // Filtrage instantané à chaque lettre tapée
                if (starAdapter != null) {
                    starAdapter.getFilter().filter(newText);
                }
                return true;
            }
        });

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Gestion du clic sur le bouton de partage
        if (item.getItemId() == R.id.share) {
            String shareText = "Découvrez les stars marocaines sur cette application Stars Gallery !";
            ShareCompat.IntentBuilder
                    .from(this)
                    .setType("text/plain")
                    .setChooserTitle("Partager via :")
                    .setText(shareText)
                    .startChooser();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}