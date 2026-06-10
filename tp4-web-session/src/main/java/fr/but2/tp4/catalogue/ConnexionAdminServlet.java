package fr.but2.tp4.catalogue;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * EXERCICE 3 : connexion de l'ADMINISTRATEUR du catalogue.
 *
 * Règle du sujet : seul le compte admin/admin peut ajouter des produits.
 * La consultation reste libre pour tout le monde.
 *
 * En cas de succès, on pose l'attribut "admin" dans la session : c'est
 * cette présence que ServletCatalogueSecurise vérifiera avant tout ajout.
 */
@WebServlet("/catalogue/connexionAdmin")
public class ConnexionAdminServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String login = request.getParameter("pLogin");
        String pwd = request.getParameter("pPwd");

        // Vérification du compte unique admin/admin
        if ("admin".equals(login) && "admin".equals(pwd)) {
            HttpSession session = request.getSession();
            // Marqueur de connexion administrateur dans la session
            session.setAttribute("admin", login);
            request.setAttribute("message", "Connexion administrateur réussie !");
        } else {
            request.setAttribute("erreur",
                "Identifiants invalides : seul admin/admin est autorisé !");
        }

        request.getRequestDispatcher("/catalogue/ResultatConnexion.jsp")
               .forward(request, response);
    }
}
