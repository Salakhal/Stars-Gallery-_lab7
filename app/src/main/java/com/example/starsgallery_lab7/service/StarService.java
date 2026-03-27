package com.example.starsgallery_lab7.service;

import com.example.starsgallery_lab7.beans.Star;
import com.example.starsgallery_lab7.dao.IDao;

import java.util.ArrayList;
import java.util.List;


public class StarService implements IDao<Star> {

    // La liste (en mémoire RAM) où nous allons stocker nos étoiles
    private List<Star> stars;

    // L'instance unique de cette classe (car nous utilisons le Singleton)
    private static StarService instance;

    // Constructeur privé : empêche la création de nouveaux objets avec le mot-clé 'new' depuis d'autres classes
    private StarService() {
        stars = new ArrayList<>(); // Initialisation d'une liste vide
        seed(); // Appel de la méthode pour remplir la liste lors du premier lancement
    }

    // Méthode publique pour obtenir l'instance unique de la classe
    public static StarService getInstance() {
        // Si l'instance n'existe pas encore, on la crée
        if (instance == null) {
            instance = new StarService();
        }
        // On retourne l'instance (nouvelle ou déjà existante)
        return instance;
    }

    // Méthode pour remplir la liste avec des données de test (jeu d'essai)
    private void seed() {
        stars.add(new Star("Emma Watson", "https://upload.wikimedia.org/wikipedia/commons/7/7f/Emma_Watson_2013.jpg", 4.5f));
        stars.add(new Star("Tom Cruise", "https://upload.wikimedia.org/wikipedia/commons/3/33/Tom_Cruise_by_Gage_Skidmore_2.jpg", 4.2f));
        stars.add(new Star("Scarlett Johansson", "https://upload.wikimedia.org/wikipedia/commons/2/2a/Scarlett_Johansson_by_Gage_Skidmore_2.jpg", 4.7f));
        stars.add(new Star("Leonardo DiCaprio", "https://upload.wikimedia.org/wikipedia/commons/2/25/Leonardo_DiCaprio_2014.jpg", 4.8f));
        stars.add(new Star("Brad Pitt", "https://upload.wikimedia.org/wikipedia/commons/4/4c/Brad_Pitt_2019_by_Glenn_Francis.jpg", 4.6f));
        stars.add(new Star("Angelina Jolie", "https://upload.wikimedia.org/wikipedia/commons/a/ad/Angelina_Jolie_2_2014.jpg", 4.4f));
        stars.add(new Star("Robert Downey Jr", "https://upload.wikimedia.org/wikipedia/commons/9/94/Robert_Downey_Jr_2014_Comic_Con_2.jpg", 4.9f));
        stars.add(new Star("Jennifer Lawrence", "https://upload.wikimedia.org/wikipedia/commons/0/0b/Jennifer_Lawrence_at_the_83rd_Academy_Awards.jpg", 4.3f));
        stars.add(new Star("Will Smith", "https://upload.wikimedia.org/wikipedia/commons/3/3f/TechCrunch_Disrupt_2019_%2848834434641%29_%28cropped%29.jpg", 4.1f));
        stars.add(new Star("Margot Robbie", "https://upload.wikimedia.org/wikipedia/commons/0/01/Margot_Robbie_at_the_2018_BAFTA_Reception.jpg", 4.8f));
    }

    // Méthode pour ajouter une nouvelle étoile à la liste (Create)
    @Override
    public boolean create(Star o) {
        return stars.add(o);
    }

    // Méthode pour modifier les informations d'une étoile existante (Update)
    @Override
    public boolean update(Star o) {
        for (Star s : stars) {
            // On cherche l'étoile correspondante grâce à son identifiant (ID)
            if (s.getId() == o.getId()) {
                // Si on la trouve, on met à jour son nom, son image et sa note
                s.setName(o.getName());
                s.setImg(o.getImg());
                s.setRating(o.getRating());
                return true; // L'opération a réussi
            }
        }
        return false; // L'étoile n'a pas été trouvée, échec de la mise à jour
    }

    // Méthode pour supprimer une étoile de la liste (Delete)
    @Override
    public boolean delete(Star o) {
        return stars.remove(o);
    }

    // Méthode pour chercher et récupérer une étoile par son ID (Read by ID)
    @Override
    public Star findById(int id) {
        for (Star s : stars) {
            if (s.getId() == id) {
                return s; // L'étoile est trouvée, on la retourne
            }
        }
        return null; // L'étoile n'est pas trouvée, on retourne null (vide)
    }

    // Méthode pour récupérer la liste complète de toutes les étoiles (Read All)
    @Override
    public List<Star> findAll() {
        return stars;
    }
}