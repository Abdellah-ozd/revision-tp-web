<%--
  EXERCICE 3 (partie 2) : calcul du statut avec une MÉTHODE JSP.

  Le sujet impose d'écrire la méthode :
      private String calculerStatut(int age)
  dans une balise de DÉCLARATION <%! %> : la méthode devient une méthode
  de la Servlet générée par Tomcat.

  Règles : mineur si âge < 18, majeur si âge <= 65, âgé/sénior si âge > 65.

  Appel de test : statut.jsp?pNom=Karim&pAge=20
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%-- DÉCLARATION de la méthode métier (hors traitement de requête) --%>
<%!
    private String calculerStatut(int age) {
        if (age < 18) {
            return "mineur";
        } else if (age <= 65) {
            return "majeur";
        } else {
            return "âgé";
        }
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Statut</title>
    <link rel="stylesheet" href="statut.css">
</head>
<body>
<%
    // Scriptlet : récupération + conversion des paramètres à chaque requête
    String nom = request.getParameter("pNom");
    int age = Integer.parseInt(request.getParameter("pAge"));
    // Appel de la méthode déclarée plus haut
    String statut = calculerStatut(age);
%>
    <p>
        Bonjour <span class="calcule"><%= nom %></span>,
        vous avez <span class="calcule"><%= age %></span> ans
        et vous êtes <span class="calcule"><%= statut %></span> !
    </p>
</body>
</html>
