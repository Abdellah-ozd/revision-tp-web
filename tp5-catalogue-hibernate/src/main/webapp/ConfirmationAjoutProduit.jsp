<%-- Confirmation d'enregistrement : le produit (avec son id GÉNÉRÉ PAR
     L'ORM) a été posé en attribut de requête par la Servlet. --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Produit enregistré</title></head>
<body>
    <h1>Enregistrement</h1>
    <p style="color:green">
        Le produit <b>${produit.nom}</b> a été enregistré dans la base
        avec l'identifiant <b>${produit.id}</b> (stock initial : ${produit.stock}).
    </p>
    <a href="index.html">Retour à l'accueil</a>
</body>
</html>
