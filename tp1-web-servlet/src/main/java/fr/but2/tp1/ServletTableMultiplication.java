package fr.but2.tp1;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * EXERCICE 7 (partie 1) : génération de la table de multiplication
 * d'un nombre envoyé en paramètre HTTP.
 *
 * Exemple d'appel : /table?nombre=7
 *
 * Illustre la génération de HTML DYNAMIQUE : le contenu de la page
 * (la table) est calculé en Java au moment de la requête.
 */
@WebServlet("/table")
public class ServletTableMultiplication extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");

        try {
            int nombre = Integer.parseInt(request.getParameter("nombre"));

            out.println("<h2>Table de multiplication de " + nombre + "</h2>");
            // border=1 pour visualiser le tableau HTML
            out.println("<table border='1' cellpadding='5'>");
            // Boucle Java classique qui génère une ligne <tr> par multiple
            for (int i = 1; i <= 10; i++) {
                out.println("<tr><td>" + nombre + " x " + i + "</td><td>"
                            + (nombre * i) + "</td></tr>");
            }
            out.println("</table>");
        } catch (NumberFormatException e) {
            out.println("Erreur : le paramètre <b>nombre</b> doit être un entier "
                        + "(exemple : /table?nombre=7)");
        }

        out.println("</body></html>");
    }
}
