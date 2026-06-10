// EXERCICE 4 (fin) : convertisseur €/$ avec useState,
// DÉCOMPOSÉ EN SOUS-COMPOSANTS (exigé par le sujet).
//
// ARCHITECTURE CHOISIE (découpage "judicieux") :
//   ConvertisseurEuroDollar  (le PARENT : détient TOUT l'état)
//   ├── SaisieMontant        (zone de saisie de la somme)
//   ├── ChoixSens            (liste déroulante €->$ / $->€)
//   └── ResultatConversion   (affichage du résultat)
//
// PRINCIPE CLÉ DU COURS : "lifting state up".
// L'état (somme, sens) vit dans le PARENT car plusieurs enfants en ont
// besoin. Les enfants reçoivent :
//   - les VALEURS en props (lecture)
//   - les FONCTIONS de modification en props (écriture)
// Les données DESCENDENT, les évènements REMONTENT.
import { useState } from 'react'

// Taux de change FIXE pour cette version (la version _API ira le chercher
// en temps réel sur internet)
const TAUX_EURO_VERS_DOLLAR = 1.08

// ---------- SOUS-COMPOSANT 1 : la saisie du montant ----------
// Composant "contrôlé" : sa valeur est pilotée par l'état du parent
// (value={somme}) et chaque frappe remonte au parent via onChangeSomme.
function SaisieMontant({ somme, onChangeSomme }) {
  return (
    <label>
      Somme à convertir :{' '}
      <input type="number"
             value={somme}
             onChange={(evenement) => onChangeSomme(evenement.target.value)} />
    </label>
  )
}

// ---------- SOUS-COMPOSANT 2 : le sens de conversion ----------
function ChoixSens({ sens, onChangeSens }) {
  return (
    <label>
      {' '}Sens :{' '}
      {/* <select> contrôlé : même principe que l'input */}
      <select value={sens}
              onChange={(evenement) => onChangeSens(evenement.target.value)}>
        <option value="EUR_VERS_USD">€ -&gt; $</option>
        <option value="USD_VERS_EUR">$ -&gt; €</option>
      </select>
    </label>
  )
}

// ---------- SOUS-COMPOSANT 3 : l'affichage du résultat ----------
function ResultatConversion({ resultat, sens }) {
  // Le symbole de la devise CIBLE dépend du sens choisi
  const symbole = sens === 'EUR_VERS_USD' ? '$' : '€'
  return (
    <p>Résultat : <strong>{resultat} {symbole}</strong></p>
  )
}

// ---------- COMPOSANT PARENT ----------
function ConvertisseurEuroDollar() {

  // Les DEUX états demandés par le sujet : la somme et le sens.
  const [somme, setSomme] = useState(0)
  const [sens, setSens] = useState('EUR_VERS_USD')

  // Le RÉSULTAT n'a pas besoin d'être un état : c'est une valeur
  // DÉRIVÉE de somme et sens, recalculée à chaque réaffichage.
  // (Le réaffichage est déjà déclenché par setSomme / setSens, donc
  // le résultat "s'actualise à chaque changement" comme exigé.)
  const resultat = (
    sens === 'EUR_VERS_USD'
      ? somme * TAUX_EURO_VERS_DOLLAR        // € -> $ : on multiplie
      : somme / TAUX_EURO_VERS_DOLLAR        // $ -> € : on divise
  ).toFixed(2)                               // arrondi à 2 décimales

  return (
    <div>
      <h3>Convertisseur €/$ (taux fixe : {TAUX_EURO_VERS_DOLLAR})</h3>
      {/* Le parent distribue état + setters à ses enfants */}
      <SaisieMontant somme={somme} onChangeSomme={setSomme} />
      <ChoixSens sens={sens} onChangeSens={setSens} />
      <ResultatConversion resultat={resultat} sens={sens} />
    </div>
  )
}

export default ConvertisseurEuroDollar
