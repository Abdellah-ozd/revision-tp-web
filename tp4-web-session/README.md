# TP4 — Gestion de sessions utilisateurs sur le Web

## Concepts clés à retenir
- **HTTP est sans état** → la `HttpSession` permet de reconnaître un utilisateur entre 2 requêtes (cookie `JSESSIONID` géré par Tomcat).
- Les **3 portées de stockage** :
  | Portée | Objet | Durée de vie |
  |---|---|---|
  | requête | `HttpServletRequest` | 1 requête |
  | session | `HttpSession` | 1 utilisateur/navigateur |
  | application | `ServletContext` | toute l'appli, tous les utilisateurs |
- `request.getSession()` crée la session si besoin, `getSession(false)` renvoie `null` sinon (à utiliser pour vérifier sans créer).
- **Ouvrir une session de connexion** = `session.setAttribute("login", login)`. **Fermer** = `session.invalidate()`.
- **Contrôle d'accès** : avant une action protégée, vérifier la présence de l'attribut dans la session, sinon refuser/rediriger.

## Contenu
| Exo | Fichiers | URL |
|---|---|---|
| 1 | `CompteurGlobalServlet` (ServletContext), `CompteurUtilisateurServlet` (HttpSession) | `/compteurGlobal`, `/compteurUtilisateur` |
| 2 | `index.html`, `ConnexionServlet` (pwd = login en MAJ), `SessionResultat.jsp`, `VerificationSessionServlet`, `DeconnexionServlet` | `/connexion`, `/verificationSession`, `/deconnexion` |
| 3 | catalogue sécurisé : `ConnexionForm.html`, `ConnexionAdminServlet` (admin/admin), `ServletCatalogueSecurise` (ajout protégé par session) | `/catalogue/...` |

Tester l'exo 1 avec **deux navigateurs différents** pour voir global vs par-utilisateur.
