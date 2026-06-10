package fr.but2.tp4.connexion;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * EXERCICE 2 : indique si une session UTILISATEUR (connexion) est en cours.
 *
 * SUBTILITÉ IMPORTANTE : getSession(false) renvoie la session existante
 * ou null, SANS en créer une nouvelle. C'est essentiel ici : une Servlet
 * de simple vérification ne doit pas créer de session "fantôme".
 */
@WebServlet("/verificationSession")
public class VerificationSessionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");

        // false = ne PAS créer de session si elle n'existe pas
        HttpSession session = request.getSession(false);
        // Connecté = session existante ET contenant l'attribut "login"
        String login = (session == null) ? null : (String) session.getAttribute("login");

        if (login != null) {
            out.println("Session en cours : vous êtes connecté avec le compte <b>"
                        + login + "</b> depuis <b>"
                        + session.getAttribute("heureConnexion") + "</b>.");
        } else {
            out.println("Aucune session utilisateur en cours.");
        }

        out.println("<br><a href='index.html'>Retour à l'accueil</a>");
        out.println("</body></html>");
    }
}
