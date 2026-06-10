package fr.but2.tp4.compteurs;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * EXERCICE 1 (partie 2) : compteur PAR UTILISATEUR, stocké dans la SESSION.
 *
 * RAPPEL DE COURS : HTTP est un protocole SANS ÉTAT (stateless). Pour
 * "reconnaître" un utilisateur entre deux requêtes, le serveur crée une
 * HttpSession identifiée par un JSESSIONID, transmis au navigateur dans
 * un COOKIE. À chaque requête suivante, le navigateur renvoie ce cookie
 * et Tomcat retrouve la bonne session.
 *
 * request.getSession() :
 *  - renvoie la session existante de l'utilisateur,
 *  - ou en CRÉE une nouvelle s'il n'en a pas
 *    (getSession(false) renverrait null au lieu de créer).
 */
@WebServlet("/compteurUtilisateur")
public class CompteurUtilisateurServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        // Récupère (ou crée) la session de CET utilisateur
        HttpSession session = request.getSession();

        // Le compteur est stocké DANS la session : chaque utilisateur a le sien
        Integer compteur = (Integer) session.getAttribute("compteur");
        if (compteur == null) {
            compteur = 0; // premier passage de cet utilisateur
        }
        compteur++;
        session.setAttribute("compteur", compteur);

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("Vous (session " + session.getId() + ") avez envoyé <b>"
                    + compteur + "</b> requête(s).");
        out.println("</body></html>");
        // TEST : avec 2 navigateurs différents (= 2 cookies JSESSIONID
        // différents = 2 sessions), chacun a SON propre compteur.
    }
}
