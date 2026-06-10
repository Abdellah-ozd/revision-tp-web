<%--
  Vue d'affichage d'UN produit recherché par son nom.

  <c:choose> gère les deux cas :
   - produit trouvé     -> affichage de ses informations
   - produit null       -> message "Aucun produit n'est enregistré..."
  Le prix étant optionnel, un <c:if> interne teste sa présence.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Résultat de la recherche</title>
</head>
<body>
    <h1>Recherche par nom</h1>

    <c:choose>
        <c:when test="${not empty produit}">
            <ul>
                <%-- L'EL appelle les getters : produit.numero -> getNumero() --%>
                <li>Numéro : ${produit.numero}</li>
                <li>Nom : ${produit.nom}</li>
                <li>Prix :
                    <c:choose>
                        <c:when test="${not empty produit.prix}">${produit.prix} €</c:when>
                        <c:otherwise>non renseigné</c:otherwise>
                    </c:choose>
                </li>
            </ul>
        </c:when>
        <c:otherwise>
            <%-- Message exact demandé par le sujet --%>
            <p>Aucun produit n'est enregistré avec le nom ${nomRecherche} !</p>
        </c:otherwise>
    </c:choose>

    <a href="index.html">Retour à l'accueil</a>
</body>
</html>
