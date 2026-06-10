package fr.but2.tp1;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * EXERCICE 5 : Servlet compteur de requêtes.
 *
 * POINT CLÉ DU COURS : il n'existe qu'UNE SEULE instance de chaque Servlet
 * dans l'application (pattern Singleton géré par Tomcat). Toutes les requêtes
 * HTTP passent par ce même objet, mais chacune est exécutée dans un THREAD
 * différent (pioché dans le pool de threads de Tomcat).
 *
 * Conséquence : l'attribut "compteur" est une RESSOURCE PARTAGÉE entre
 * plusieurs threads -> il faut protéger son accès avec "synchronized"
 * pour éviter les accès concurrents (race condition).
 */
@WebServlet("/compteur")
public class ServletCompteur extends HttpServlet {

    /** Compteur partagé par toutes les requêtes (état de la Servlet). */
    private int compteur = 0;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Bloc critique : un seul thread à la fois peut incrémenter + lire
        // le compteur. Sans synchronized, deux requêtes simultanées
        // pourraient lire la même valeur et afficher le même numéro.
        int valeur;
        synchronized (this) {
            compteur++;
            valeur = compteur;
        }

        // Petit raffinement pour le suffixe ère/ème
        String suffixe = (valeur == 1) ? "ère" : "ème";
        out.println("<html><body>");
        out.println("Cette requête http est la " + valeur + " " + suffixe);
        out.println("</body></html>");

        /*
         * QUESTION DU SUJET : comment créer un compteur GLOBAL à toute
         * l'application, c-à-d commun à TOUTES les Servlets ?
         *
         * RÉPONSE : utiliser le ServletContext, l'objet unique partagé par
         * toute l'application web :
         *
         *   ServletContext ctx = getServletContext();
         *   synchronized (ctx) {
         *       Integer c = (Integer) ctx.getAttribute("compteurGlobal");
         *       if (c == null) c = 0;
         *       ctx.setAttribute("compteurGlobal", c + 1);
         *   }
         *
         * (voir TP4 : CompteurGlobalServlet pour l'implémentation complète)
         */
    }
}
