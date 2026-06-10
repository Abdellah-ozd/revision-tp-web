package fr.but2.tp5.entites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * ENTITÉ JPA "Produit" : classe POJO dont les instances seront stockées
 * dans (et reconstruites depuis) la base de données MySQL.
 *
 * LES ANNOTATIONS JPA (imposées par le sujet) :
 *  - @Entity          : déclare la classe comme entité de persistance
 *  - @Table           : nom de la table associée (sinon = nom de la classe)
 *  - @Id              : désigne l'attribut clé primaire
 *  - @GeneratedValue  : la valeur de la clé est générée AUTOMATIQUEMENT.
 *                       IDENTITY = utilise l'AUTO_INCREMENT de MySQL
 *  - @Column          : caractéristiques de la colonne (nom, nullable, taille...)
 *
 * À partir de ces annotations + schema-generation=update, Hibernate crée
 * lui-même la table :  T_Produit (id, nom, stock)
 */
@Entity
@Table(name = "T_Produit")
public class Produit {

    /** Identifiant : clé primaire générée par l'ORM/la BD (auto-increment). */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nom du produit : obligatoire (nullable=false) et limité à 50 caractères. */
    @Column(nullable = false, length = 50)
    private String nom;

    /** Quantité en stock. */
    @Column(nullable = false)
    private int stock;

    /**
     * Constructeur SANS paramètres : OBLIGATOIRE pour JPA !
     * Hibernate l'utilise (par réflexion) pour reconstruire les objets
     * à partir des lignes de la table.
     */
    public Produit() {
    }

    /** Constructeur métier : l'id n'est PAS fourni, c'est l'ORM qui le génère. */
    public Produit(String nom, int stock) {
        this.nom = nom;
        this.stock = stock;
    }

    // Getters / setters : nécessaires pour JPA et pour l'EL des JSP
    public Long getId() { return id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public String toString() {
        // Pratique pour les tests manuels en console
        return "Produit{id=" + id + ", nom='" + nom + "', stock=" + stock + "}";
    }
}
