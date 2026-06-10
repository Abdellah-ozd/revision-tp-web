<%-- EXERCICE 3 : affichage d'un produit recherché par nom (cf. TP3) --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Recherche par nom</title></head>
<body>
    <h1>Recherche par nom</h1>
    <c:choose>
        <c:when test="${not empty produit}">
            <ul>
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
            <p>Aucun produit n'est enregistré avec le nom ${nomRecherche} !</p>
        </c:otherwise>
    </c:choose>
    <a href="index.html">Retour à l'accueil du catalogue</a>
</body>
</html>
