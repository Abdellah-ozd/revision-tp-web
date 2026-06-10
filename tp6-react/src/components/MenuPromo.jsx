// EXERCICE 6 : composant de NAVIGATION entre les pages d'accueil
// des promos BUT1, BUT2 et BUT3, avec React Router.
//
// Prérequis (déjà dans package.json) : npm i react-router-dom
//
// <Link to="..."> est l'équivalent React Router du <a href="...">.
// DIFFÉRENCE FONDAMENTALE : Link change l'URL et le composant affiché
// SANS recharger la page (pas d'aller-retour serveur) -> c'est ça,
// une SPA (Single Page Application). Un <a href> classique, lui,
// recharge entièrement la page.
import { Link } from 'react-router-dom'

function MenuPromo() {
  return (
    <nav>
      {/* Chaque lien pointe vers une ROUTE déclarée dans App.jsx */}
      <Link to="/promo/BUT1">Accueil BUT1</Link>
      {' | '}
      <Link to="/promo/BUT2">Accueil BUT2</Link>
      {' | '}
      <Link to="/promo/BUT3">Accueil BUT3</Link>
    </nav>
  )
}

export default MenuPromo
