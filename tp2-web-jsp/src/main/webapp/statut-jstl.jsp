<%--
  EXERCICE 3 (partie 3) : réécriture de statut.jsp avec la bibliothèque JSTL.

  POURQUOI JSTL ? Les scriptlets <% %> mélangent Java et HTML : c'est
  difficile à maintenir. JSTL fournit des BALISES (comme du HTML) pour
  la logique : conditions, boucles... La page redevient "que des balises".

  La directive taglib importe la bibliothèque "core" (préfixe c).
  ATTENTION (JSTL 3 / Jakarta) : l'uri est jakarta.tags.core
  (et non plus http://java.sun.com/jsp/jstl/core)

  Balises imposées par le sujet : <c:choose> et <c:when> (le switch/case
  de JSTL), complétées par <c:otherwise> (le default).
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Statut (JSTL)</title>
    <link rel="stylesheet" href="statut.css">
</head>
<body>
    <p>
        Bonjour <span class="calcule">${param.pNom}</span>,
        vous avez <span class="calcule">${param.pAge}</span> ans
        et vous êtes
        <span class="calcule">
        <%-- c:choose = switch ; chaque c:when = un case avec sa condition EL --%>
        <c:choose>
            <c:when test="${param.pAge < 18}">mineur</c:when>
            <c:when test="${param.pAge <= 65}">majeur</c:when>
            <c:otherwise>âgé</c:otherwise>
        </c:choose>
        </span> !
    </p>
</body>
</html>
