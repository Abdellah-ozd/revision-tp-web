package fr.but2.tp1;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * EXERCICE 6 (partie 1) : Servlet avec paramètres HTTP.
 *
 * Les paramètres HTTP sont transmis :
 *  - dans l'URL pour une requête GET  : /accueil?nom=Karim&age=20
 *  - dans le corps de la requête pour un POST (formulaire)
 *
 * Dans les deux cas on les récupère avec request.getParameter("nomDuParam").
 * ATTENTION : getParameter renvoie toujours une String (ou null si absent),
 * il faut donc convertir soi-même (Integer.parseInt) pour les nombres.
 */
@WebServlet("/accueil")
public class ServletAccueil extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        // Récupération des deux paramètres HTTP envoyés par le formulaire
        String nom = request.getParameter("nom");
        String age = request.getParameter("age");

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        // Cas d'erreur basique : paramètre manquant
        if (nom == null || age == null) {
            out.println("Erreur : les paramètres <b>nom</b> et <b>age</b> sont obligatoires !");
        } else {
            out.println("Bonjour " + nom + ", vous avez " + age + " ans !");
        }
        out.println("</body></html>");
    }
}
