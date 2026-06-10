package fr.but2.tp1;

import java.io.IOException;
import java.io.PrintWriter;

import com.fathzer.soft.javaluator.DoubleEvaluator;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * EXERCICE 8 : évaluation d'expressions arithmétiques QUELCONQUES
 * (ex : "(2+3)*4/5") à l'aide de la bibliothèque externe Javaluator.
 *
 * La bibliothèque est importée via la dépendance Maven déclarée dans pom.xml
 * (équivalent à déposer le .jar dans webapp/WEB-INF/lib).
 *
 * On utilise la classe DoubleEvaluator et sa méthode :
 *     Double evaluate(String expression)
 */
@WebServlet("/evaluer")
public class EvaluerExpressionsArithmetiques extends HttpServlet {

    /*
     * L'évaluateur est "stateless" (sans état) : on peut le partager entre
     * toutes les requêtes sans problème de concurrence -> attribut d'instance.
     */
    private final DoubleEvaluator evaluateur = new DoubleEvaluator();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");

        String expression = request.getParameter("expression");

        if (expression == null || expression.isBlank()) {
            out.println("Erreur : fournir le paramètre <b>expression</b> "
                        + "(exemple : /evaluer?expression=(2%2B3)*4)");
        } else {
            try {
                // Javaluator fait tout le travail de parsing + calcul
                Double resultat = evaluateur.evaluate(expression);
                out.println(expression + " = <b>" + resultat + "</b>");
            } catch (IllegalArgumentException e) {
                // Levée si l'expression est mal formée
                out.println("Expression invalide : " + expression);
            }
        }

        out.println("</body></html>");
    }
}
