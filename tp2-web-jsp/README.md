# TP2 — Développement Web avec le langage JSP

## Concepts clés à retenir
- Une **JSP est compilée en Servlet** par Tomcat au 1er appel : c'est du HTML avec du Java inséré.
- Balises JSP :
  - `<%@ page %>` directive, `<%@ taglib %>` import de bibliothèque de balises
  - `<%! %>` **déclaration** → attributs/méthodes de la Servlet générée (partagés entre requêtes !)
  - `<% %>` **scriptlet** → exécuté à chaque requête
  - `<%= %>` **expression** → valeur insérée dans le HTML
- **EL (Expression Language)** : `${param.pNom}` ≡ `request.getParameter("pNom")`.
- **JSTL** (`<%@ taglib uri="jakarta.tags.core" prefix="c" %>`) : `c:if`, `c:choose`/`c:when`/`c:otherwise`, `c:forEach` — pour sortir le Java des pages.

## Contenu
| Exo | Fichier | Test |
|---|---|---|
| 2 | `accueil.jsp` | date + compteur de requêtes |
| 3 | `bienvenue.jsp` + `bienvenue.css` | `?pNom=Karim&pAge=20` |
| 3 | `statut.jsp` + `statut.css` | méthode dans `<%! %>` |
| 3 | `statut-jstl.jsp` | version `c:choose`/`c:when` |
| 4 | `table.jsp` | `?pNombre=7` avec `c:forEach` |
