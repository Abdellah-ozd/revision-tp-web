# Révision TP Complément Web (R4.A.10) - BUT2 Informatique

Repo de révision regroupant les **6 TP corrigés** du module Complément Web,
chacun entièrement commenté en français pour réviser les concepts.

Environnement : **Java 17**, **Tomcat 10.1+** (Servlet 6.0 / JSP 3.1 / Jakarta EE 10),
**JPA 3.0 / Hibernate 6.3**, **MySQL 8**, **React 18 / Vite**.

## Les 6 TP

| TP | Dossier | Thème | Concepts clés |
|----|---------|-------|---------------|
| 1 | `tp1-web-servlet/` | Servlets | `doGet`/`doPost`, paramètres, `ServletContext`, compteur global |
| 2 | `tp2-web-jsp/` | JSP | EL, scriptlets `<% %>`, déclarations `<%! %>`, JSTL (`c:if`, `c:choose`, `c:forEach`) |
| 3 | `tp3-web-jsp-servlet/` | Servlet + JSP | Pattern MVC : `setAttribute` + `RequestDispatcher.forward` |
| 4 | `tp4-web-session/` | Sessions | `HttpSession`, authentification, `invalidate()`, catalogue sécurisé |
| 5 | `tp5-catalogue-hibernate/` | JPA / Hibernate | `@Entity`, `EntityManager`, transactions, dirty checking, JPQL |
| 6 | `tp6-react/` | React | composants, props, `useState`, `useEffect`, `fetch`, React Router |

> Chaque dossier possède son propre `README.md` avec le détail des concepts.

## Compiler / lancer

**TP Java (1 à 5)** : projets Maven. Pour chacun :
```bash
cd tpX-...
mvn clean package      # génère un .war dans target/
# déployer le .war dans Tomcat (ou : mvn tomcat10:run selon config)
```
Le TP5 nécessite une base MySQL `catalogue-bd` (voir `tp5-catalogue-hibernate/README.md`).

**TP React (6)** :
```bash
cd tp6-react
npm install
npm run dev
```

## Pousser sur GitHub
```bash
git init
git add .
git commit -m "Révision TP Complément Web - 6 TP corrigés et commentés"
git branch -M main
git remote add origin https://github.com/TON_PSEUDO/revision-tp-web.git
git push -u origin main
```
