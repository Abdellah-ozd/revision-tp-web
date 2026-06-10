// EXERCICE 6 : la page principale App avec React Router.
//
// Le sujet demande : "Coder la page principale App permettant d'aller
// sur la page handleChangeLangue (= AccueilMultiLingues) ou la page
// ConvertisseurEuroDollar en cliquant leurs URL (<a href>) respectives."
//
// FONCTIONNEMENT DE REACT ROUTER :
//  - <BrowserRouter> : active le routage côté CLIENT (il observe l'URL
//    du navigateur). Tout le routage doit être à l'intérieur.
//  - <Routes> : conteneur qui sélectionne LA route correspondant à l'URL
//  - <Route path="..." element={...}> : associe une URL à un composant.
//    Quand l'URL matche le path, l'element est affiché.
// Aucune requête n'est envoyée au serveur lors de la navigation :
// React remplace juste le composant affiché (SPA).
import { BrowserRouter, Routes, Route, Link } from 'react-router-dom'

// Les composants des différents exercices
import AccueilBUT2 from './components/AccueilBUT2'
import Actualites from './components/Actualites'
import Compteur from './components/Compteur'
import AccueilMultiLingues from './components/AccueilMultiLingues'
import ConvertisseurEuroDollar from './components/ConvertisseurEuroDollar'
import ConvertisseurEuroDollar_API from './components/ConvertisseurEuroDollar_API'
import PagePromo from './components/PagePromo'

// ---------- Page d'accueil : le sommaire de tous les exercices ----------
function PageAccueil() {
  return (
    <div>
      <h1>TP6 React - Sommaire</h1>

      {/* Démonstration des composants "simples" directement sur l'accueil */}
      <AccueilBUT2 />
      <Actualites />
      <Compteur />

      <h2>Pages accessibles par URL (React Router)</h2>
      <ul>
        {/* Les liens demandés par le sujet vers les deux pages.
            (Link = la façon React Router de faire un <a href> sans
            recharger la page ; l'URL change bien dans le navigateur.) */}
        <li><Link to="/changeLangue">Accueil multilingue (handleChangeLangue)</Link></li>
        <li><Link to="/convertisseur">Convertisseur Euro/Dollar</Link></li>
        <li><Link to="/convertisseurAPI">Convertisseur Euro/Dollar (taux temps réel via API)</Link></li>
        <li><Link to="/promo/BUT2">Pages d'accueil des promos (avec MenuPromo)</Link></li>
      </ul>
    </div>
  )
}

function App() {
  return (
    // Le routeur englobe TOUTE l'application
    <BrowserRouter>
      <Routes>
        {/* path="/" : la racine du site -> page sommaire */}
        <Route path="/" element={<PageAccueil />} />

        {/* Les deux pages demandées par le sujet */}
        <Route path="/changeLangue" element={<AccueilMultiLingues />} />
        <Route path="/convertisseur" element={<ConvertisseurEuroDollar />} />

        {/* Bonus : la version API du convertisseur */}
        <Route path="/convertisseurAPI" element={<ConvertisseurEuroDollar_API />} />

        {/* Route DYNAMIQUE : :nomPromo est un paramètre d'URL
            -> /promo/BUT1, /promo/BUT2, /promo/BUT3 affichent la même
            page PagePromo, qui lit le paramètre avec useParams() */}
        <Route path="/promo/:nomPromo" element={<PagePromo />} />
      </Routes>
    </BrowserRouter>
  )
}

export default App
