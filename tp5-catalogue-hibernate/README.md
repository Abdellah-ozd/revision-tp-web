# TP5 (TP1.5) — Persistance de données avec JPA et Hibernate

## L'architecture à connaître par cœur
```
Application (Servlet/JSP)
   └── JPA (interface, spécification Jakarta)
         └── Hibernate (ORM = implémentation de JPA)
               └── JDBC (interface)
                     └── Driver MySQL (implémentation)
                           └── BD MySQL (catalogue-bd)
```

## Concepts clés
- **Entité JPA** = POJO annoté : `@Entity`, `@Table`, `@Id`, `@GeneratedValue(IDENTITY)`, `@Column(nullable=false)`. **Constructeur vide obligatoire.**
- **persistence.xml** dans `src/main/resources/META-INF` : déclare l'unité de persistance (url JDBC, user, dialect, `schema-generation.database.action=update` pour créer les tables automatiquement).
- **EntityManagerFactory** : 1 seul par appli (lourd) → attribut **static**. **EntityManager** : 1 par instance de `PersistanceHibernate` → créé dans le constructeur.
- Opérations : `persist` (INSERT), `find` (SELECT par id), modification d'une entité gérée dans une transaction → **UPDATE automatique** (dirty checking).
- **Toute écriture** : `em.getTransaction().begin()` ... `commit()`.
- **JPQL** : `SELECT p FROM Produit p` → porte sur la classe, pas sur la table.
- Couche web : formulaires avec **`<input type="hidden" name="fonction">`** pour indiquer l'opération à `GestionProduitsServlet`.

## Mise en route
1. Démarrer MySQL, créer la base `catalogue-bd`.
2. Adapter user/password dans `persistence.xml`.
3. Lancer `TestsManuels.main()` puis vérifier `SELECT * FROM T_Produit;`.
4. Déployer sur Tomcat → `index.html`.
