# TP3 — Collaboration Servlet + JSP

## Concept clé : à chacun son rôle (SRP)
Servlet et JSP peuvent faire les mêmes choses, mais :
- **Servlet** (langage objet) → idéale pour **recevoir et router** les requêtes HTTP + faire les calculs (Contrôleur).
- **JSP** (langage à balises) → idéale pour **générer le HTML** dynamique (Vue).

## La mécanique à connaître par cœur (tombera au TP noté !)
```java
// 1) la Servlet pose le résultat dans la requête
request.setAttribute("statut", statut);
// 2) transfert CÔTÉ SERVEUR vers la JSP (l'URL ne change pas dans le navigateur)
request.getRequestDispatcher("/StatutReponse.jsp").forward(request, response);
```
Puis côté JSP : `${statut}` (attribut) et `${param.pNom}` (paramètre HTTP).

**Paramètre vs attribut** : un *paramètre* vient du client (toujours `String`), un *attribut* est posé par le serveur (n'importe quel `Object`).

## Deux sous-projets
- `statut/` : formulaire → `StatutServlet` → `StatutReponse.jsp`
- `catalogue/` : `Catalogue.java` (métier pur, testé en JUnit) + `ServletCatalogue` mappée sur `/catalogue/*` (routage avec `getPathInfo()`) + 3 JSP avec `c:if`, `c:choose`, `c:forEach`

Tests : `cd catalogue && mvn test`
