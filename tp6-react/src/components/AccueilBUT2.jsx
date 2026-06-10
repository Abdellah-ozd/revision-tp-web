// EXERCICE 2 : composant React STATIQUE.
//
// RAPPEL DE COURS : un composant React "moderne" est une simple FONCTION
// JavaScript qui retourne du JSX (du HTML écrit dans le JS).
// Le nom du composant commence TOUJOURS par une MAJUSCULE.
//
// On importe son fichier CSS : Vite l'injectera dans la page.
import './AccueilBUT2.css'

function AccueilBUT2() {
  // Le JSX retourné décrit le morceau de page que ce composant affiche.
  // className remplace l'attribut HTML "class" (mot réservé en JS).
  return (
    <p className="accueil-but2">Un bonjour de ma page React !</p>
  )
}

// export default : permet d'importer le composant ailleurs
// (import AccueilBUT2 from './components/AccueilBUT2')
export default AccueilBUT2
