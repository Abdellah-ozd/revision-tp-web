package fr.but2.tp1;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * EXERCICE 7 (partie 2) : évaluation d'opérations arithmétiques.
 *
 * L'opération et les deux nombres sont saisis dans le formulaire
 * calculatrice.html et transmis en HTTP à cette Servlet.
 *
 * Opérations acceptées : +, -, *, /, puissance (pow) et racine carrée (sqrt).
 * Toute autre opération renvoie : "opération {op} non supportée !"
 */
@WebServlet("/calculatrice")
public class ServletCalculatrice extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");

        try {
            double nb1 = Double.parseDouble(request.getParameter("nb1"));
            // nb2 est facultatif pour la racine carrée -> on le lit "prudemment"
            String nb2Str = request.getParameter("nb2");
            String operation = request.getParameter("operation");

            // Le switch sur String (Java 7+) route vers le bon calcul.
            // L'instruction "yield" renvoie la valeur du bloc (switch expression Java 14+).
            Double resultat = switch (operation) {
                case "+"    -> nb1 + Double.parseDouble(nb2Str);
                case "-"    -> nb1 - Double.parseDouble(nb2Str);
                case "*"    -> nb1 * Double.parseDouble(nb2Str);
                case "/"    -> nb1 / Double.parseDouble(nb2Str);
                case "pow"  -> Math.pow(nb1, Double.parseDouble(nb2Str));
                case "sqrt" -> Math.sqrt(nb1);   // un seul opérande nécessaire
                default     -> null;             // opération inconnue
            };

            if (resultat == null) {
                // Message exact demandé par le sujet
                out.println("opération " + operation + " non supportée !");
            } else {
                out.println("Résultat : <b>" + resultat + "</b>");
            }
        } catch (Exception e) {
            out.println("Erreur : vérifiez que les nombres saisis sont valides !");
        }

        out.println("</body></html>");
    }
}
