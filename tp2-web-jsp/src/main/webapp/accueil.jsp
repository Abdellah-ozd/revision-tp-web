<%--
  EXERCICE 2 : page JSP affichant la date du jour + compteur de requêtes.

  RAPPEL DE COURS : une JSP est en réalité COMPILÉE PAR TOMCAT EN SERVLET
  au premier appel. C'est donc l'équivalent d'une Servlet, mais écrite
  "à l'envers" : du HTML dans lequel on insère du Java, au lieu de Java
  qui imprime du HTML.

  Les balises JSP utilisées ici :
   - <%@ page ... %>  : directive de configuration de la page
   - <%! ... %>       : DÉCLARATION -> attributs/méthodes de la Servlet générée
                        (partagés entre TOUTES les requêtes !)
   - <% ... %>        : SCRIPTLET -> code exécuté à chaque requête (dans _jspService)
   - <%= ... %>       : EXPRESSION -> valeur affichée dans le HTML
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"
         import="java.util.Date, java.text.SimpleDateFormat" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Accueil JSP</title>
</head>
<body>
    <h1>Bienvenue !</h1>

    <%-- Scriptlet : exécuté à CHAQUE requête, on y crée la date courante --%>
    <%
        Date maintenant = new Date();
        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy 'à' HH:mm:ss");
    %>

    <%-- Expression : la valeur est insérée dans le HTML généré --%>
    <p>Nous sommes le <b><%= format.format(maintenant) %></b></p>

    <%--
      DÉCLARATION : "compteur" devient un ATTRIBUT de la Servlet générée.
      Comme pour le TP1, c'est une ressource PARTAGÉE entre les threads :
      on doit l'incrémenter dans un bloc synchronized.
    --%>
    <%! private int compteur = 0; %>

    <%
        int valeur;
        synchronized (this) {
            compteur++;
            valeur = compteur;
        }
    %>
    <p>Cette page a reçu <b><%= valeur %></b> requête(s) depuis son chargement.</p>
</body>
</html>
