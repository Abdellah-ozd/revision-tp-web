package fr.but2.tp4.compteurs;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * EXERCICE 1 (partie 1) : compteur GLOBAL = nombre de requêtes reçues de
 * TOUS les utilisateurs de l'application.
 *
 * LES 3 PORTÉES (scopes) DE STOCKAGE CÔTÉ SERVEUR — à connaître absolument :
 *  - request  (HttpServletRequest)  : durée de vie = UNE requête
 *  - session  (HttpSession)         : durée de vie = UN utilisateur (navigateur)
 *  - application (ServletContext)   : durée de vie = TOUTE l'application,
 *                                     PARTAGÉ entre tous les utilisateurs
 *                                     et toutes les Servlets
 *
 * Pour un compteur global, c'est donc le ServletContext qu'il faut utiliser.
 */
@WebServlet("/compteurGlobal")
public class CompteurGlobalServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        // L'objet UNIQUE partagé par toute l'application web
        ServletContext contexte = getServletContext();

        int valeur;
        // Le contexte est accédé par plusieurs threads -> bloc synchronized
        synchronized (contexte) {
            Integer compteur = (Integer) contexte.getAttribute("compteurGlobal");
            if (compteur == null) {
                compteur = 0; // première requête : l'attribut n'existe pas encore
            }
            valeur = compteur + 1;
            contexte.setAttribute("compteurGlobal", valeur);
        }

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("L'application a reçu <b>" + valeur
                    + "</b> requête(s), tous utilisateurs confondus.");
        out.println("</body></html>");
        // TEST : ouvrir cette URL dans 2 navigateurs différents ->
        // le compteur continue de croître : il est bien GLOBAL.
    }
}
