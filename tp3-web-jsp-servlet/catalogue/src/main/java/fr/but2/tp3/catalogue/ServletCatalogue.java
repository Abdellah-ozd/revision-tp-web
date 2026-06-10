package fr.but2.tp3.catalogue;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet CONTRÔLEUR du catalogue.
 *
 * Le sujet impose trois URL :
 *  - POST /catalogue/ajout    -> ajout d'un produit
 *  - GET  /catalogue/nom      -> recherche par nom
 *  - GET  /catalogue/prixMax  -> recherche par prix maximum
 *
 * ASTUCE DE MAPPING : le pattern "/catalogue/*" capte toutes les URL
 * commençant par /catalogue/. On lit ensuite request.getPathInfo() qui
 * renvoie la partie APRÈS /catalogue (ex : "/ajout") pour router.
 *
 * On respecte aussi la sémantique HTTP :
 *  - POST = modification de l'état du serveur (ajout)  -> doPost
 *  - GET  = simple consultation                        -> doGet
 */
@WebServlet("/catalogue/*")
public class ServletCatalogue extends HttpServlet {

    /*
     * UNE seule instance de catalogue partagée par toutes les requêtes :
     * la Servlet étant un singleton, son attribut joue le rôle de
     * "stockage applicatif" (les méthodes de Catalogue sont synchronized).
     */
    private final Catalogue catalogue = new Catalogue();

    /** POST /catalogue/ajout : ajout d'un produit. */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Encodage des paramètres POST (accents dans les noms de produits)
        request.setCharacterEncoding("UTF-8");

        if (!"/ajout".equals(request.getPathInfo())) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String nom = request.getParameter("pNom");
        String prixStr = request.getParameter("pPrix");
        // Le prix est OPTIONNEL : on ne le convertit que s'il est saisi
        Double prix = (prixStr == null || prixStr.isBlank())
                      ? null
                      : Double.valueOf(prixStr);

        try {
            Produit produit = catalogue.ajouterProduit(nom, prix);
            // Message de confirmation transmis à la JSP par attribut
            request.setAttribute("message",
                "Le produit n°" + produit.getNumero() + " \"" + produit.getNom()
                + "\" a été ajouté avec succès !");
        } catch (IllegalArgumentException e) {
            // Message d'erreur (nom vide ou doublon)
            request.setAttribute("erreur", e.getMessage());
        }

        // Transfert côté serveur vers la vue de confirmation
        request.getRequestDispatcher("/ConfirmationAjoutProduit.jsp")
               .forward(request, response);
    }

    /** GET /catalogue/nom ou /catalogue/prixMax : consultations. */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getPathInfo(); // partie après /catalogue

        switch (path) {
            case "/nom" -> {
                String nom = request.getParameter("pNom");
                Produit produit = catalogue.rechercherParNom(nom);
                // produit peut être null : la JSP gèrera ce cas avec c:if
                request.setAttribute("produit", produit);
                request.setAttribute("nomRecherche", nom);
                request.getRequestDispatcher("/AfficherUnProduit.jsp")
                       .forward(request, response);
            }
            case "/prixMax" -> {
                double prixMax = Double.parseDouble(request.getParameter("pPrixMax"));
                List<Produit> produits = catalogue.rechercherParPrixMax(prixMax);
                request.setAttribute("produits", produits);
                request.setAttribute("prixMaxRecherche", prixMax);
                request.getRequestDispatcher("/AfficherLesProduits.jsp")
                       .forward(request, response);
            }
            default -> response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}
