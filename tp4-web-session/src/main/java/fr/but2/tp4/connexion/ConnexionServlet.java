package fr.but2.tp4.connexion;

import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * EXERCICE 2 : Servlet de traitement des demandes de connexion.
 *
 * Règle d'authentification du sujet : connexion acceptée si et seulement si
 * le mot de passe est égal au login mis en majuscules.
 *
 * "Ouvrir une session" = AJOUTER LE LOGIN DANS LA SESSION de l'utilisateur.
 * En effet, Tomcat crée des sessions automatiquement ; ce qui distingue un
 * utilisateur "connecté" c'est la PRÉSENCE de l'attribut "login" dans sa session.
 */
@WebServlet("/connexion")
public class ConnexionServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String login = request.getParameter("pLogin");
        String pwd = request.getParameter("pPwd");

        // Session de l'utilisateur (créée si elle n'existe pas)
        HttpSession session = request.getSession();

        // CAS 1 : une session de connexion est DÉJÀ ouverte (login déjà présent)
        String loginExistant = (String) session.getAttribute("login");
        if (loginExistant != null) {
            request.setAttribute("message",
                "Vous êtes déjà connecté avec votre compte : " + loginExistant
                + " à " + session.getAttribute("heureConnexion") + " !");
        }
        // CAS 2 : identifiants valides -> ouverture de session
        else if (pwd != null && login != null && pwd.equals(login.toUpperCase())) {
            // L'OUVERTURE DE SESSION = ajout du login dans la session
            session.setAttribute("login", login);
            // On mémorise aussi l'heure de connexion (utile pour les autres Servlets)
            String heure = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            session.setAttribute("heureConnexion", heure);

            request.setAttribute("message",
                "Vous êtes maintenant connecté avec votre compte : " + login + " !");
        }
        // CAS 3 : identifiants invalides
        else {
            request.setAttribute("erreur", "Login ou mot de passe incorrect !");
        }

        // Quelle que soit l'issue, on transfère vers la JSP de résultat
        request.getRequestDispatcher("/SessionResultat.jsp")
               .forward(request, response);
    }
}
