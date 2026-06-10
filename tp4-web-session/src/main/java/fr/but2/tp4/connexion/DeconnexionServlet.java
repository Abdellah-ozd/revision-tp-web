package fr.but2.tp4.connexion;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * EXERCICE 2 : fermeture de la session en cours.
 *
 * La fermeture se fait avec session.invalidate() (méthode imposée par le
 * sujet) : la session et TOUS ses attributs sont détruits côté serveur.
 * Au prochain getSession(), une session toute neuve sera créée.
 */
@WebServlet("/deconnexion")
public class DeconnexionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");

        // On ne crée pas de session juste pour la détruire -> getSession(false)
        HttpSession session = request.getSession(false);

        if (session != null && session.getAttribute("login") != null) {
            String login = (String) session.getAttribute("login");
            // Destruction de la session côté serveur
            session.invalidate();
            out.println("Au revoir <b>" + login + "</b>, vous êtes déconnecté !");
        } else {
            // Message d'erreur si aucune session de connexion n'existe
            out.println("Erreur : aucune session à fermer, vous n'êtes pas connecté !");
        }

        out.println("<br><a href='index.html'>Retour à l'accueil</a>");
        out.println("</body></html>");
    }
}
