package fr.but2.tp4.catalogue;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * EXERCICE 3 : évolution du catalogue du TP3 avec SÉCURISATION de l'ajout.
 *
 * Règles :
 *  - consultation (GET /nom, /prixMax) : LIBRE, pas de session nécessaire
 *  - ajout (POST /ajout) : RÉSERVÉ à l'administrateur connecté
 *    -> on vérifie la présence de l'attribut "admin" dans la session
 *       AVANT d'exécuter l'ajout. C'est le schéma classique de contrôle
 *       d'accès par session.
 */
@WebServlet("/catalogue/produits/*")
public class ServletCatalogueSecurise extends HttpServlet {

    private final Catalogue catalogue = new Catalogue();

    /** POST /catalogue/produits/ajout : ajout RÉSERVÉ à l'admin. */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        if (!"/ajout".equals(request.getPathInfo())) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        // ===== CONTRÔLE D'ACCÈS PAR SESSION =====
        // getSession(false) : ne crée pas de session, renvoie null si absente
        HttpSession session = request.getSession(false);
        boolean estAdmin = (session != null && session.getAttribute("admin") != null);

        if (!estAdmin) {
            // Pas connecté en admin -> on refuse et on renvoie vers le formulaire
            request.setAttribute("erreur",
                "Accès refusé : vous devez être connecté en administrateur "
                + "(admin/admin) pour ajouter un produit !");
            request.getRequestDispatcher("/catalogue/ConnexionForm.html")
                   .forward(request, response);
            return; // IMPORTANT : on stoppe le traitement ici
        }

        // ===== Admin connecté : ajout autorisé (même logique qu'au TP3) =====
        String nom = request.getParameter("pNom");
        String prixStr = request.getParameter("pPrix");
        Double prix = (prixStr == null || prixStr.isBlank()) ? null : Double.valueOf(prixStr);

        try {
            Produit produit = catalogue.ajouterProduit(nom, prix);
            request.setAttribute("message", "Le produit n°" + produit.getNumero()
                + " \"" + produit.getNom() + "\" a été ajouté avec succès !");
        } catch (IllegalArgumentException e) {
            request.setAttribute("erreur", e.getMessage());
        }

        request.getRequestDispatcher("/catalogue/ConfirmationAjoutProduit.jsp")
               .forward(request, response);
    }

    /** GET : consultations LIBRES (aucune vérification de session). */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getPathInfo();

        switch (path) {
            case "/nom" -> {
                String nom = request.getParameter("pNom");
                request.setAttribute("produit", catalogue.rechercherParNom(nom));
                request.setAttribute("nomRecherche", nom);
                request.getRequestDispatcher("/catalogue/AfficherUnProduit.jsp")
                       .forward(request, response);
            }
            case "/prixMax" -> {
                double prixMax = Double.parseDouble(request.getParameter("pPrixMax"));
                List<Produit> produits = catalogue.rechercherParPrixMax(prixMax);
                request.setAttribute("produits", produits);
                request.setAttribute("prixMaxRecherche", prixMax);
                request.getRequestDispatcher("/catalogue/AfficherLesProduits.jsp")
                       .forward(request, response);
            }
            default -> response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}
