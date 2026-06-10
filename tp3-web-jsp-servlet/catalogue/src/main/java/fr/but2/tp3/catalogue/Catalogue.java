package fr.but2.tp3.catalogue;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe MÉTIER (Modèle) : stocke la liste des produits et réalise les
 * opérations d'ajout et de consultation.
 *
 * SÉPARATION DES RESPONSABILITÉS (le coeur du TP3) :
 *  - Catalogue.java        -> logique métier PURE, aucun import jakarta.* :
 *                             testable en JUnit sans serveur web !
 *  - ServletCatalogue.java -> réception/routage HTTP
 *  - les pages JSP         -> affichage HTML
 */
public class Catalogue {

    /** Stockage en mémoire des produits (pas encore de BD : ce sera le TP5). */
    private final List<Produit> produits = new ArrayList<>();

    /** Générateur du numéro automatique des produits. */
    private int prochainNumero = 1;

    /**
     * Ajoute un produit au catalogue.
     *
     * @param nom  obligatoire (clé de gestion)
     * @param prix optionnel (null accepté)
     * @return le produit créé
     * @throws IllegalArgumentException si le nom est vide ou déjà utilisé
     */
    public synchronized Produit ajouterProduit(String nom, Double prix) {
        // Le nom est obligatoire
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom du produit est obligatoire !");
        }
        // Le nom est une CLÉ : pas de doublon autorisé
        if (rechercherParNom(nom) != null) {
            throw new IllegalArgumentException("Un produit nommé " + nom + " existe déjà !");
        }
        // Numéro attribué automatiquement par l'application
        Produit produit = new Produit(prochainNumero++, nom, prix);
        produits.add(produit);
        return produit;
    }

    /**
     * Recherche un produit par son nom (clé de gestion).
     * @return le produit ou null si aucun produit ne porte ce nom
     */
    public synchronized Produit rechercherParNom(String nom) {
        for (Produit p : produits) {
            if (p.getNom().equalsIgnoreCase(nom)) {
                return p;
            }
        }
        return null;
    }

    /**
     * Recherche tous les produits dont le prix est inférieur ou égal
     * au prix maximum donné. Les produits SANS prix (null) sont exclus.
     */
    public synchronized List<Produit> rechercherParPrixMax(double prixMax) {
        List<Produit> resultat = new ArrayList<>();
        for (Produit p : produits) {
            if (p.getPrix() != null && p.getPrix() <= prixMax) {
                resultat.add(p);
            }
        }
        return resultat;
    }

    /** @return le nombre de produits (utile pour les tests) */
    public synchronized int taille() {
        return produits.size();
    }
}
