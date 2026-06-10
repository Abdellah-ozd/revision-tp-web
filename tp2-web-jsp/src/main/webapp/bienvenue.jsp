<%--
  EXERCICE 3 (partie 1) : message d'accueil personnalisé.

  POINT CLÉ : l'objet implicite "param" de l'EL (Expression Language)
  donne accès aux paramètres HTTP : ${param.pNom} équivaut à
  request.getParameter("pNom") mais en beaucoup plus lisible.

  Appel de test : bienvenue.jsp?pNom=Karim&pAge=20
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Bienvenue</title>
    <!-- Le style est externalisé dans un fichier CSS (demandé par le sujet) -->
    <link rel="stylesheet" href="bienvenue.css">
</head>
<body>
    <%-- La classe css "message" affiche en bleu,
         la classe "infoPerso" affiche en gras --%>
    <p class="message">
        Bonjour <span class="infoPerso">${param.pNom}</span>,
        vous avez <span class="infoPerso">${param.pAge}</span> ans !
    </p>
</body>
</html>
