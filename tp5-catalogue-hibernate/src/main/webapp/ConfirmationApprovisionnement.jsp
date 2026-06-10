<%-- Confirmation de la modification du stock (UPDATE fait par Hibernate
     via le dirty checking dans changerStock) --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Stock modifié</title></head>
<body>
    <h1>Approvisionnement</h1>
    <c:choose>
        <c:when test="${not empty produit}">
            <p style="color:green">
                Le stock du produit <b>${produit.nom}</b> (n°${produit.id})
                est maintenant de <b>${produit.stock}</b> unités.
            </p>
        </c:when>
        <c:otherwise>
            <p style="color:red">Erreur : produit introuvable !</p>
        </c:otherwise>
    </c:choose>
    <a href="index.html">Retour à l'accueil</a>
</body>
</html>
