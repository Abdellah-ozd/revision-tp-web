<%--
  Vue de résultat : affiche le statut calculé par StatutServlet.

  ACCÈS AUX DONNÉES EN EL :
   - ${param.pNom}  : paramètre HTTP envoyé par le formulaire (client)
   - ${statut}      : ATTRIBUT de requête posé par la Servlet avec setAttribute
                      (l'EL cherche automatiquement dans les attributs de
                       page, requête, session puis application)
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Votre statut</title>
</head>
<body>
    <p>
        Bonjour <b>${param.pNom}</b>, vous avez <b>${param.pAge}</b> ans
        et vous êtes <b>${statut}</b> !
    </p>
    <a href="StatutForm.html">Retour au formulaire</a>
</body>
</html>
