package fr.but2.tp5.tests;

import fr.but2.tp5.entites.Produit;
import fr.but2.tp5.persistance.PersistanceHibernate;

/**
 * TESTS MANUELS de la couche de persistance (demandés par le sujet).
 *
 * "Manuel" = on exécute ce main() (clic droit > Run As > Java Application)
 * puis on VÉRIFIE le contenu de la base dans MySQL Workbench / PHPMyAdmin :
 *   SELECT * FROM T_Produit;
 *
 * Prérequis : serveur MySQL démarré + base catalogue-bd créée.
 */
public class TestsManuels {

    public static void main(String[] args) {

        PersistanceHibernate persistance = new PersistanceHibernate();

        // ----- Test 1 : enregistrerProduit -----
        System.out.println("=== Test enregistrerProduit ===");
        Produit clavier = persistance.enregistrerProduit("Clavier");
        Produit ecran = persistance.enregistrerProduit("Écran");
        // Les id doivent avoir été générés automatiquement par l'ORM
        System.out.println("Créé : " + clavier);
        System.out.println("Créé : " + ecran);

        // ----- Test 2 : rechercherProduitParId -----
        System.out.println("=== Test rechercherProduitParId ===");
        Produit trouve = persistance.rechercherProduitParId(clavier.getId());
        System.out.println("Trouvé : " + trouve);
        Produit absent = persistance.rechercherProduitParId(9999L);
        System.out.println("Id inexistant -> " + absent + " (null attendu)");

        // ----- Test 3 : changerStock -----
        System.out.println("=== Test changerStock ===");
        Produit approvisionne = persistance.changerStock(clavier.getId(), 25);
        System.out.println("Après approvisionnement : " + approvisionne);

        // ----- Test 4 : listerProduits (consultation du catalogue) -----
        System.out.println("=== Test listerProduits ===");
        persistance.listerProduits().forEach(System.out::println);

        persistance.fermer();
        System.out.println("Tests terminés : vérifier la table T_Produit dans MySQL !");
    }
}
