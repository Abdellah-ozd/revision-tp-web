package fr.but2.tp3.catalogue;

/**
 * Classe métier représentant un produit du catalogue.
 *
 * Un produit est décrit par (cf. sujet) :
 *  - son numéro : attribué AUTOMATIQUEMENT par l'application
 *  - son nom    : clé de gestion, OBLIGATOIRE
 *  - son prix   : OPTIONNEL (d'où le type Double objet, qui accepte null,
 *                 plutôt que double primitif)
 *
 * C'est un simple POJO (Plain Old Java Object) : attributs privés +
 * constructeur + getters. Les getters sont indispensables : l'EL des JSP
 * accède aux propriétés via les getters (${produit.nom} appelle getNom()).
 */
public class Produit {

    private final int numero;
    private final String nom;
    private final Double prix; // Double (objet) car le prix est optionnel -> peut être null

    public Produit(int numero, String nom, Double prix) {
        this.numero = numero;
        this.nom = nom;
        this.prix = prix;
    }

    public int getNumero() {
        return numero;
    }

    public String getNom() {
        return nom;
    }

    public Double getPrix() {
        return prix;
    }
}
