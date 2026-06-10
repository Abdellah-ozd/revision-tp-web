package fr.but2.tp4.catalogue;

/** Produit du catalogue (repris du TP3) : numéro auto, nom obligatoire, prix optionnel. */
public class Produit {

    private final int numero;
    private final String nom;
    private final Double prix;

    public Produit(int numero, String nom, Double prix) {
        this.numero = numero;
        this.nom = nom;
        this.prix = prix;
    }

    public int getNumero() { return numero; }
    public String getNom() { return nom; }
    public Double getPrix() { return prix; }
}
