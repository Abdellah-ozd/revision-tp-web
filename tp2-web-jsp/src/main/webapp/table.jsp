<%--
  EXERCICE 4 : table de multiplication du nombre transmis dans pNombre.

  Appel de test : table.jsp?pNombre=7

  Version JSTL : la boucle <c:forEach> remplace le for Java.
   - var    : variable de boucle
   - begin  : valeur de départ
   - end    : valeur de fin (incluse)
  L'EL fait directement la multiplication : ${param.pNombre * i}
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Table de multiplication</title>
</head>
<body>
    <h2>Table de multiplication de ${param.pNombre}</h2>

    <table border="1" cellpadding="5">
        <c:forEach var="i" begin="1" end="10">
            <tr>
                <td>${param.pNombre} x ${i}</td>
                <td>${param.pNombre * i}</td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
