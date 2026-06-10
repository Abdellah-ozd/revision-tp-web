package fr.but2.tp5.persistance;

import java.util.List;

import fr.but2.tp5.entites.Produit;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Couche de PERSISTANCE : toutes les opérations d'accès à la base passent ici.
 *
 * ARCHITECTURE DEMANDÉE PAR LE SUJET :
 *  - EntityManagerFactory : objet LOURD à créer -> UN SEUL pour toute
 *    l'application => attribut de CLASSE (static).
 *    Il lit persistence.xml et ouvre le "pont" vers la BD.
 *  - EntityManager : objet léger qui exécute les opérations de persistance
 *    (persist, find, merge, remove, requêtes JPQL)
 *    -> UNE instance PAR OBJET PersistanceHibernate, créée dans le constructeur.
 *
 * LE CONCEPT CLÉ : on manipule des OBJETS Java, Hibernate traduit en SQL.
 *  - em.persist(obj)  -> INSERT
 *  - em.find(C, id)   -> SELECT ... WHERE id = ?
 *  - modification d'une entité GÉRÉE dans une transaction -> UPDATE automatique
 */
public class PersistanceHibernate {

    /**
     * UN SEUL EntityManagerFactory dans l'application (attribut de classe).
     * "catalogueUnit" = le nom de l'unité déclarée dans persistence.xml.
     */
    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("catalogueUnit");

    /** Un EntityManager par instance de PersistanceHibernate. */
    private final EntityManager em;

    public PersistanceHibernate() {
        // Création de l'EntityManager dans le constructeur (cf. sujet)
        this.em = emf.createEntityManager();
    }

    /**
     * Enregistre un nouveau produit (stock initial à 0).
     *
     * TOUTE ÉCRITURE doit être encadrée par une TRANSACTION :
     *   begin() -> opérations -> commit() (ou rollback() en cas d'erreur)
     */
    public Produit enregistrerProduit(String nom) {
        Produit produit = new Produit(nom, 0);

        em.getTransaction().begin();
        // persist : l'objet devient une entité GÉRÉE, Hibernate fera l'INSERT.
        // L'id est généré et injecté dans l'objet au commit (IDENTITY).
        em.persist(produit);
        em.getTransaction().commit();

        return produit;
    }

    /**
     * Recherche un produit par son identifiant.
     * find = SELECT par clé primaire. Renvoie null si l'id n'existe pas.
     * Lecture seule -> pas besoin de transaction.
     */
    public Produit rechercherProduitParId(Long id) {
        return em.find(Produit.class, id);
    }

    /**
     * Modifie le stock d'un produit.
     *
     * MÉCANISME IMPORTANT (dirty checking) : une entité chargée avec find()
     * est GÉRÉE par l'EntityManager. Si on la modifie DANS une transaction,
     * Hibernate détecte le changement et génère l'UPDATE tout seul au commit.
     * Pas besoin d'appeler une méthode "update" explicite !
     */
    public Produit changerStock(Long id, int nouveauStock) {
        em.getTransaction().begin();

        Produit produit = em.find(Produit.class, id);
        if (produit != null) {
            produit.setStock(nouveauStock); // -> UPDATE automatique au commit
        }

        em.getTransaction().commit();
        return produit; // null si l'id n'existe pas
    }

    /**
     * Consultation de tout le catalogue avec une requête JPQL.
     * JPQL ressemble à SQL mais porte sur les ENTITÉS et leurs attributs :
     * "Produit" est la classe Java, pas la table T_Produit !
     */
    public List<Produit> listerProduits() {
        return em.createQuery("SELECT p FROM Produit p", Produit.class)
                 .getResultList();
    }

    /** Libère l'EntityManager (à appeler en fin d'utilisation). */
    public void fermer() {
        em.close();
    }
}
