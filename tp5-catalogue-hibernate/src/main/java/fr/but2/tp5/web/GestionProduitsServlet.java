package fr.but2.tp5.web;

import java.io.IOException;

import fr.but2.tp5.entites.Produit;
import fr.but2.tp5.persistance.PersistanceHibernate;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Couche WEB du TP5 : Servlet unique de gestion des produits.
 *
 * PARTICULARITÉ DEMANDÉE PAR LE SUJET : chaque formulaire envoie un
 * PARAMÈTRE CACHÉ (input type="hidden") nommé "fonction" qui indique
 * l'opération demandée. La Servlet route selon sa valeur :
 *   - "enregistrer"     -> enregistrement d'un nouveau produit
 *   - "rechercher"      -> recherche par identifiant
 *   - "approvisionner"  -> modification du stock
 *
 * (C'est une alternative au routage par URL/* vu au TP3 : ici une seule
 *  URL /gestionProduits, et le "switch" se fait sur un paramètre.)
 *
 * Cette Servlet ne fait AUCUN accès direct à la BD : elle DÉLÈGUE tout
 * à la couche de persistance (PersistanceHibernate). Architecture en couches :
 *   formulaire HTML -> Servlet (web) -> PersistanceHibernate -> Hibernate -> MySQL
 */
@WebServlet("/gestionProduits")
public class GestionProduitsServlet extends HttpServlet {

    /** Une instance de la couche de persistance pour toute la Servlet. */
    private final PersistanceHibernate persistance = new PersistanceHibernate();

    /**
     * Tout passe par service-like : on accepte GET et POST en routant
     * les deux vers le même traitement (les formulaires utilisent POST
     * pour les écritures et GET pour la consultation).
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        traiter(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        traiter(request, response);
    }

    /** Routage selon le paramètre caché "fonction". */
    private void traiter(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        // Valeur du champ caché envoyé par le formulaire
        String fonction = request.getParameter("fonction");

        switch (fonction) {

            // ===== Fonction 1 : enregistrement d'un nouveau produit =====
            case "enregistrer" -> {
                String nom = request.getParameter("pNom");
                Produit produit = persistance.enregistrerProduit(nom);
                request.setAttribute("produit", produit);
                request.getRequestDispatcher("/ConfirmationAjoutProduit.jsp")
                       .forward(request, response);
            }

            // ===== Fonction 2 : recherche par identifiant =====
            case "rechercher" -> {
                Long id = Long.valueOf(request.getParameter("pId"));
                Produit produit = persistance.rechercherProduitParId(id);
                request.setAttribute("produit", produit); // peut être null
                request.setAttribute("idRecherche", id);
                request.getRequestDispatcher("/AfficherUnProduit.jsp")
                       .forward(request, response);
            }

            // ===== Fonction 3 : modification du stock =====
            case "approvisionner" -> {
                // pIdProduit vient du champ caché de ModifierStock.jsp
                Long id = Long.valueOf(request.getParameter("pIdProduit"));
                int stock = Integer.parseInt(request.getParameter("pStock"));
                Produit produit = persistance.changerStock(id, stock);
                request.setAttribute("produit", produit);
                request.getRequestDispatcher("/ConfirmationApprovisionnement.jsp")
                       .forward(request, response);
            }

            default -> response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                                          "fonction inconnue : " + fonction);
        }
    }
}
