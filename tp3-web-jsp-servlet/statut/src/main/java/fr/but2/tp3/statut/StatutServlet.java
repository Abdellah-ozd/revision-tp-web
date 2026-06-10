package fr.but2.tp3.statut;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * TP3 : collaboration Servlet + JSP.
 *
 * IDÉE CENTRALE DU TP : chaque techno joue SON rôle (principe SRP) :
 *  - la Servlet (Java objet)  -> RÉCEPTION et ROUTAGE de la requête + calculs
 *  - la JSP (langage à balises) -> GÉNÉRATION de la page HTML de réponse
 *
 * Mécanique de transfert (vue en cours - RequestDispatcher) :
 *  1. La Servlet stocke les résultats dans la requête : request.setAttribute(...)
 *  2. Elle obtient un dispatcher : request.getRequestDispatcher("/page.jsp")
 *  3. Elle TRANSFÈRE la requête CÔTÉ SERVEUR : dispatcher.forward(request, response)
 *     -> le navigateur ne voit rien, l'URL ne change pas (≠ sendRedirect)
 */
@WebServlet("/statut")
public class StatutServlet extends HttpServlet {

    /** Logique métier : calcule le statut à partir de l'âge. */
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
            throws ServletException, IOException {

        // 1) Récupération des paramètres HTTP envoyés par StatutForm.html
        String nom = request.getParameter("pNom");
        int age = Integer.parseInt(request.getParameter("pAge"));

        // 2) Calcul métier
        String statut = calculerStatut(age);

        // 3) Transmission du résultat à la JSP via les ATTRIBUTS de la requête.
        //    DIFFÉRENCE IMPORTANTE :
        //    - paramètre (getParameter)  : vient du CLIENT, toujours String
        //    - attribut  (set/getAttribute) : posé par le SERVEUR, n'importe quel Object
        request.setAttribute("statut", statut);
        // nom et âge restent accessibles dans la JSP via ${param.pNom} / ${param.pAge}

        // 4) Transfert côté serveur vers la page JSP d'affichage
        request.getRequestDispatcher("/StatutReponse.jsp")
               .forward(request, response);
    }
}
