package fr.but2.tp3.catalogue;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests AUTOMATIQUES de la classe métier Catalogue (demandés par le sujet).
 *
 * C'est possible UNIQUEMENT parce que Catalogue ne dépend pas de l'API
 * Servlet : la logique métier est testée sans serveur web.
 * Lancer avec : mvn test
 */
class CatalogueTest {

    private Catalogue catalogue;

    /** Exécuté avant CHAQUE test : on repart d'un catalogue vide. */
    @BeforeEach
    void setUp() {
        catalogue = new Catalogue();
    }

    @Test
    void ajouterProduit_attribueUnNumeroAutomatique() {
        Produit p1 = catalogue.ajouterProduit("Clavier", 49.99);
        Produit p2 = catalogue.ajouterProduit("Souris", null);

        // Les numéros doivent être attribués automatiquement et croissants
        assertEquals(1, p1.getNumero());
        assertEquals(2, p2.getNumero());
        assertEquals(2, catalogue.taille());
    }

    @Test
    void ajouterProduit_accepteUnPrixNull() {
        // Le prix est OPTIONNEL : null doit être accepté
        Produit p = catalogue.ajouterProduit("Souris", null);
        assertNull(p.getPrix());
    }

    @Test
    void ajouterProduit_refuseUnNomVide() {
        // Le nom est OBLIGATOIRE : une exception est attendue
        assertThrows(IllegalArgumentException.class,
                     () -> catalogue.ajouterProduit("  ", 10.0));
    }

    @Test
    void ajouterProduit_refuseLesDoublonsDeNom() {
        catalogue.ajouterProduit("Clavier", 49.99);
        // Le nom est une CLÉ : pas deux produits avec le même nom
        assertThrows(IllegalArgumentException.class,
                     () -> catalogue.ajouterProduit("Clavier", 20.0));
    }

    @Test
    void rechercherParNom_trouveLeProduit() {
        catalogue.ajouterProduit("Clavier", 49.99);
        Produit trouve = catalogue.rechercherParNom("Clavier");
        assertNotNull(trouve);
        assertEquals("Clavier", trouve.getNom());
    }

    @Test
    void rechercherParNom_renvoieNullSiAbsent() {
        assertNull(catalogue.rechercherParNom("Inexistant"));
    }

    @Test
    void rechercherParPrixMax_filtreCorrectement() {
        catalogue.ajouterProduit("Clavier", 49.99);
        catalogue.ajouterProduit("Écran", 199.0);
        catalogue.ajouterProduit("Souris", null); // sans prix -> exclu

        List<Produit> resultat = catalogue.rechercherParPrixMax(100.0);

        // Seul le clavier est <= 100 € (la souris sans prix est exclue)
        assertEquals(1, resultat.size());
        assertEquals("Clavier", resultat.get(0).getNom());
    }
}
