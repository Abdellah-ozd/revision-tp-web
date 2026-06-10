<%--
  Affichage d'un produit recherché par identifiant.
  Si trouvé : informations + LIEN vers la page de modification de stock,
  en transmettant pIdProduit en paramètre http de la JSP (cf. sujet).
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Produit</title></head>
<body>
    <h1>Résultat de la recherche</h1>

    <c:choose>
        <c:when test="${not empty produit}">
            <ul>
                <li>Identifiant : ${produit.id}</li>
                <li>Nom : ${produit.nom}</li>
                <li>Stock : ${produit.stock}</li>
            </ul>
            <%-- L'id du produit est transmis en paramètre http à la JSP
                 de modification de stock --%>
            <a href="ModifierStock.jsp?pIdProduit=${produit.id}">
                Modifier le stock de ce produit
            </a>
        </c:when>
        <c:otherwise>
            <p style="color:red">Aucun produit avec l'identifiant ${idRecherche} !</p>
        </c:otherwise>
    </c:choose>

    <br><a href="index.html">Retour à l'accueil</a>
</body>
</html>
