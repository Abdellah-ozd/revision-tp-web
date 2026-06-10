// EXERCICE 6 : page d'accueil d'une promo.
// Le sujet demande "d'ajouter le composant de navigation MenuPromo.jsx
// au composant AccueilPromo.jsx" : on COMPOSE donc les deux ici.
//
// useParams() est un hook de React Router : il récupère les paramètres
// DYNAMIQUES de l'URL. Pour la route "/promo/:nomPromo", l'URL
// /promo/BUT2 donne { nomPromo: 'BUT2' }.
// -> UNE seule page sert les 3 promos au lieu de 3 pages copiées-collées.
import { useParams } from 'react-router-dom'
import MenuPromo from './MenuPromo'
import AccueilPromo from './AccueilPromo'

function PagePromo() {
  // Extraction du nom de la promo depuis l'URL
  const { nomPromo } = useParams()

  // Une couleur différente par promo (objet utilisé comme dictionnaire)
  const couleurs = { BUT1: 'green', BUT2: 'blue', BUT3: 'purple' }

  return (
    <div>
      {/* Le menu de navigation est présent sur chaque page de promo */}
      <MenuPromo />
      {/* On réutilise AccueilPromo (exo 3) en lui passant les props */}
      <AccueilPromo promo={nomPromo} couleurTexte={couleurs[nomPromo] || 'black'} />
    </div>
  )
}

export default PagePromo
