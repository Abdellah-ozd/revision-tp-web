package fr.but2.tp1;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * EXERCICE 6 (partie 2) : calcul du statut d'une personne.
 *
 * Règles du sujet :
 *  - mineur si âge < 18
 *  - majeur si 18 <= âge <= 65
 *  - sénior si âge > 65
 */
@WebServlet("/statut")
public class ServletStatut extends HttpServlet {

    /**
     * Méthode métier séparée du code HTTP : bonne pratique (principe SRP
     * vu en cours), la logique de calcul est testable indépendamment.
     */
    private String calculerStatut(int age) {
        if (age < 18) {
            return "mineur";
        } else if (age <= 65) {
            return "majeur";
        } else {
            return "sénior";
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");

        try {
            String nom = request.getParameter("nom");
            // Conversion String -> int : peut lever NumberFormatException
            // si l'utilisateur n'a pas saisi un nombre -> bloc try/catch
            int age = Integer.parseInt(request.getParameter("age"));

            String statut = calculerStatut(age);
            out.println("Bonjour " + nom + ", vous avez " + age
                        + " ans et vous êtes " + statut + " !");
        } catch (NumberFormatException e) {
            out.println("Erreur : l'âge doit être un nombre entier !");
        }

        out.println("</body></html>");
    }
}
