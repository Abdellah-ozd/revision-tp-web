# TP6 - React

Application front-end React (générée avec Vite) couvrant les exercices du TP.

## Lancer le projet
```bash
npm install        # installe react, react-dom, react-router-dom, vite
npm run dev        # lance le serveur de dev sur http://localhost:5173
```

## Concepts clés
| Notion | Fichier | À retenir |
|---|---|---|
| Composant = fonction qui retourne du JSX | `AccueilBUT2.jsx` | Nom en MAJUSCULE, `className` au lieu de `class` |
| **Props** (paramètres en lecture seule) | `AccueilPromo.jsx` | Passées comme des attributs HTML, jamais modifiées dans l'enfant |
| Affichage de liste avec `.map()` + `key` | `Actualites.jsx` | L'équivalent React du `c:forEach` de JSTL |
| **useState** (état + re-render auto) | `Compteur.jsx`, `AccueilMultiLingues.jsx` | Toujours passer par le setter, jamais muter directement |
| Décomposition en sous-composants | `ConvertisseurEuroDollar.jsx` | "Lifting state up" : l'état vit dans le parent, descend en props |
| **useEffect** + dépendances | `AccueilPromo.jsx` (`[promo]`), `ConvertisseurEuroDollar_API.jsx` (`[]`) | `[]` = exécuté 1 seule fois au montage -> optimise les appels API |
| `fetch` / `async` / `await` | `ConvertisseurEuroDollar_API.jsx` | Appels HTTP asynchrones (taux de change temps réel) |
| **React Router** | `App.jsx`, `MenuPromo.jsx`, `PagePromo.jsx` | `<Link>` change l'URL sans recharger (SPA) ; `useParams()` lit les params d'URL |

## Architecture du convertisseur (sous-composants)
```
ConvertisseurEuroDollar   <- détient l'état (somme, sens)
├── SaisieMontant         <- input contrôlé
├── ChoixSens             <- select contrôlé
└── ResultatConversion    <- affiche le résultat (valeur dérivée)
```
