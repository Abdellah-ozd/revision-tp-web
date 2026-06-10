<%-- EXERCICE 3 : affichage des produits filtrés par prix maximum (cf. TP3) --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Produits trouvés</title></head>
<body>
    <h1>Produits à moins de ${prixMaxRecherche} €</h1>
    <c:choose>
        <c:when test="${not empty produits}">
            <table border="1" cellpadding="5">
                <tr><th>Numéro</th><th>Nom</th><th>Prix</th></tr>
                <c:forEach items="${produits}" var="p">
                    <tr><td>${p.numero}</td><td>${p.nom}</td><td>${p.prix} €</td></tr>
                </c:forEach>
            </table>
        </c:when>
        <c:otherwise>
            <p>Aucun produit ne correspond au prix ${prixMaxRecherche} !</p>
        </c:otherwise>
    </c:choose>
    <a href="index.html">Retour à l'accueil du catalogue</a>
</body>
</html>
