<%--
  Formulaire de MODIFICATION DU STOCK.

  C'est une page JSP (et non HTML) car elle est DYNAMIQUE : elle reçoit
  l'identifiant du produit concerné en PARAMÈTRE HTTP (pIdProduit),
  transmis par la page d'affichage d'un produit (AfficherUnProduit.jsp).
  Cet id est replacé dans un champ caché pour être renvoyé à la Servlet.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Modifier le stock</title>
</head>
<body>
    <h1>Modifier le stock du produit n°${param.pIdProduit}</h1>

    <form method="POST" action="gestionProduits">
        <%-- Deux champs cachés : la fonction demandée + l'id du produit --%>
        <input type="hidden" name="fonction" value="approvisionner">
        <input type="hidden" name="pIdProduit" value="${param.pIdProduit}">

        Nouveau stock : <input type="number" name="pStock" min="0" required> <br><br>
        <button type="submit">Valider</button>
    </form>
    <a href="index.html">Retour à l'accueil</a>
</body>
</html>
