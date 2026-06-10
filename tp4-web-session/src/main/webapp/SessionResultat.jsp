<%--
  EXERCICE 2 : page de résultat de la tentative de connexion.
  Affiche le message (succès ou déjà connecté) ou l'erreur, posés en
  attributs de requête par ConnexionServlet.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Résultat de connexion</title>
</head>
<body>
    <h1>Résultat</h1>

    <c:if test="${not empty message}">
        <p style="color:green">${message}</p>
    </c:if>

    <c:if test="${not empty erreur}">
        <p style="color:red">${erreur}</p>
    </c:if>

    <a href="index.html">Retour à l'accueil</a>
</body>
</html>
