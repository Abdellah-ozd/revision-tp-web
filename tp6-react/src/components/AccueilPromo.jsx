// EXERCICES 3 et 5 : composant DYNAMIQUE paramétré par les PROPS.
//
// LES PROPS = les "paramètres" d'un composant, passés comme des attributs
// HTML par le composant parent :
//     <AccueilPromo promo="BUT2" couleurTexte="blue" />
// Ils arrivent dans l'objet "props" (ici déstructuré directement).
// IMPORTANT : les props sont EN LECTURE SEULE dans le composant.
import { useEffect } from 'react'

function AccueilPromo({ promo, couleurTexte }) {

  // EXERCICE 5 : le hook useEffect synchronise le composant avec une
  // entité EXTERNE à React : ici le titre de l'onglet du navigateur
  // (document.title fait partie du DOM réel, hors de l'arbre React).
  //
  // Le tableau de DÉPENDANCES [promo] signifie : ré-exécuter cet effet
  // SEULEMENT quand la valeur de promo change (et au 1er affichage).
  useEffect(() => {
    document.title = 'Accueil ' + promo
  }, [promo])

  return (
    // Style "inline" en JSX : un OBJET JavaScript {{ propriété: valeur }}
    // (double accolade : la 1re ouvre le JS, la 2e est l'objet littéral)
    <h2 style={{ color: couleurTexte }}>
      Bonjour les {promo}
    </h2>
  )
}

export default AccueilPromo
