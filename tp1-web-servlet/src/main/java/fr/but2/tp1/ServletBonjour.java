package fr.but2.tp1;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * EXERCICE 4 : première Servlet "accueil statique".
 *
 * Une Servlet est une classe Java qui hérite de HttpServlet et qui est
 * exécutée par le moteur de Servlet (Catalina dans Tomcat) à chaque
 * réception d'une requête HTTP.
 *
 * L'annotation @WebServlet associe l'URL /bonjour à cette classe.
 * URL complète : http://localhost:8080/tp1-web-servlet/bonjour
 * (le sujet demande de supprimer le fichier WEB-INF/web.xml car le mapping
 *  se fait ici par annotation et non par fichier XML)
 */
@WebServlet("/bonjour")
public class ServletBonjour extends HttpServlet {

    /**
     * doGet est appelée par le conteneur à chaque requête HTTP de type GET.
     * - request  : objet représentant la requête entrante (paramètres, en-têtes...)
     * - response : objet permettant de construire la réponse HTTP renvoyée au navigateur
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        // On indique au navigateur que le corps de la réponse est du HTML en UTF-8
        response.setContentType("text/html;charset=UTF-8");

        // PrintWriter : flux de sortie dans lequel on écrit la réponse HTML
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<body>");
        // Version demandée : le mot BUT2 en rouge et en gras SANS fichier css,
        // donc avec du style "inline" directement dans la balise <span>.
        out.println("Bonjour, je suis en <span style='color:red; font-weight:bold;'>BUT2</span> !");
        out.println("</body>");
        out.println("</html>");
    }
}
