package fr.but2.tp4.catalogue;

import java.util.ArrayList;
import java.util.List;

/** Classe métier du catalogue (identique au TP3 : ajout + consultations). */
public class Catalogue {

    private final List<Produit> produits = new ArrayList<>();
    private int prochainNumero = 1;

    public synchronized Produit ajouterProduit(String nom, Double prix) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom du produit est obligatoire !");
        }
        if (rechercherParNom(nom) != null) {
            throw new IllegalArgumentException("Un produit nommé " + nom + " existe déjà !");
        }
        Produit produit = new Produit(prochainNumero++, nom, prix);
        produits.add(produit);
        return produit;
    }

    public synchronized Produit rechercherParNom(String nom) {
        for (Produit p : produits) {
            if (p.getNom().equalsIgnoreCase(nom)) {
                return p;
            }
        }
        return null;
    }

    public synchronized List<Produit> rechercherParPrixMax(double prixMax) {
        List<Produit> resultat = new ArrayList<>();
        for (Produit p : produits) {
            if (p.getPrix() != null && p.getPrix() <= prixMax) {
                resultat.add(p);
            }
        }
        return resultat;
    }
}
