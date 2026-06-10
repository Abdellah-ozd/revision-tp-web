<%--
  Vue de confirmation d'ajout : affiche soit le message de succès,
  soit le message d'erreur posé par la Servlet (attributs de requête).

  La balise <c:if> teste la présence (non-nullité) de chaque attribut :
  ${not empty message} est vrai si "message" existe et n'est pas vide.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Confirmation d'ajout</title>
</head>
<body>
    <h1>Ajout de produit</h1>

    <c:if test="${not empty message}">
        <p style="color:green">${message}</p>
    </c:if>

    <c:if test="${not empty erreur}">
        <p style="color:red">Erreur : ${erreur}</p>
    </c:if>

    <%-- Lien de retour exigé par le sujet --%>
    <a href="index.html">Retour à l'accueil</a>
</body>
</html>
