// EXERCICE 4 : gestion de l'ÉTAT d'un composant avec le hook useState.
//
// POURQUOI PAS UNE SIMPLE VARIABLE ? Parce que React ne "voit" pas les
// variables locales changer. useState déclare une donnée d'ÉTAT :
// quand on la modifie via son setter, React RECALCULE et RÉAFFICHE
// automatiquement le composant (et seulement lui !).
import { useState } from 'react'

function Compteur() {

  // useState(0) : déclare l'état "compteur" initialisé à 0.
  // Renvoie un tableau [valeurActuelle, fonctionDeModification]
  // qu'on déstructure. RÈGLE D'OR : ne JAMAIS modifier compteur
  // directement, TOUJOURS passer par setCompteur.
  const [compteur, setCompteur] = useState(0)

  return (
    <div>
      <h3>Compteur : {compteur}</h3>
      {/* onClick : gestionnaire d'évènement. On lui passe une FONCTION
          (fléchée) et non un appel direct. setCompteur déclenche le
          réaffichage avec la nouvelle valeur. */}
      <button onClick={() => setCompteur(compteur + 1)}>+</button>
      <button onClick={() => setCompteur(compteur - 1)}>-</button>
    </div>
  )
}

export default Compteur
