# TP1 — Développement Web avec l'API Servlet

## Concepts clés à retenir
- Une **Servlet** = classe Java héritant de `HttpServlet`, exécutée par Tomcat à chaque requête HTTP.
- Mapping URL → classe via l'annotation `@WebServlet("/url")` (supprimer `web.xml`).
- `doGet`/`doPost` reçoivent `HttpServletRequest` (lecture des paramètres avec `getParameter`, **toujours en String**) et `HttpServletResponse` (écriture HTML via `getWriter()`).
- **Une seule instance** de Servlet, plusieurs threads → protéger les ressources partagées avec `synchronized` (cf. `ServletCompteur`).
- Compteur **global à l'application** → `ServletContext` (`getServletContext().setAttribute(...)`).
- Bibliothèque externe (Javaluator) → dépendance Maven ou jar dans `WEB-INF/lib`.

## Contenu
| Exo | Fichier | URL |
|---|---|---|
| 4 | `ServletBonjour` | `/bonjour` |
| 5 | `ServletCompteur` | `/compteur` |
| 6 | `ServletAccueil`, `ServletStatut`, `accueil.html` | `/accueil`, `/statut` |
| 7 | `ServletTableMultiplication`, `ServletCalculatrice`, `calculatrice.html` | `/table?nombre=7`, `/calculatrice` |
| 8 | `EvaluerExpressionsArithmetiques` | `/evaluer?expression=(2+3)*4` |

## Lancement
Projet *Dynamic Web Project* converti en Maven. Déployer sur Tomcat 11 depuis Eclipse (`Run As > Run on Server`) puis ouvrir `http://localhost:8080/tp1-web-servlet/accueil.html`.
