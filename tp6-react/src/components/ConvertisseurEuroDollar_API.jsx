// EXERCICES 4 et 5 : convertisseur €/$ avec taux de change EN TEMPS RÉEL
// récupérés via l'API https://www.exchangerate-api.com
//
// VERSION OPTIMISÉE (exercice 5) : grâce au hook useEffect avec un tableau
// de dépendances VIDE [], l'appel HTTP à l'API n'est fait qu'UNE SEULE FOIS
// au chargement (montage) du composant, et non à chaque conversion.
// Sans cette optimisation, on appellerait fetch() dans le calcul du
// résultat -> 1 requête réseau à CHAQUE frappe clavier = gaspillage !
import { useState, useEffect } from 'react'

// URL de l'API : l'endpoint "open" renvoie les taux ayant l'EURO pour base
// au format JSON : { ..., "rates": { "USD": 1.08, "GBP": 0.85, ... } }
const URL_API = 'https://open.er-api.com/v6/latest/EUR'

function ConvertisseurEuroDollar_API() {

  // États de la conversion (identiques à la version sans API)
  const [somme, setSomme] = useState(0)
  const [sens, setSens] = useState('EUR_VERS_USD')

  // État pour le TAUX récupéré du serveur. null = "pas encore reçu",
  // ce qui permet d'afficher un message de chargement.
  const [taux, setTaux] = useState(null)

  // ----- L'APPEL À L'API, UNE SEULE FOIS, AVEC useEffect -----
  useEffect(() => {
    // Les fonctions fetch/async/await imposées par le sujet :
    // on déclare une fonction ASYNCHRONE interne puis on l'appelle
    // (le callback de useEffect ne peut pas être directement async).
    async function chargerTaux() {
      try {
        // 1) await fetch(...) : envoie la requête HTTP GET et attend
        //    la réponse SANS bloquer l'interface (asynchrone)
        const reponse = await fetch(URL_API)
        // 2) await reponse.json() : parse le corps JSON de la réponse
        const donnees = await reponse.json()
        // 3) on stocke le taux EUR->USD dans l'état -> réaffichage
        setTaux(donnees.rates.USD)
      } catch (erreur) {
        console.error('Echec de récupération des taux :', erreur)
      }
    }
    chargerTaux()
  }, [])
  // ^^^^ TABLEAU DE DÉPENDANCES VIDE : l'effet ne dépend d'aucune donnée,
  // il n'est donc exécuté qu'au PREMIER affichage (montage) du composant.
  // C'est EXACTEMENT l'optimisation demandée par l'exercice 5.

  // Tant que la réponse de l'API n'est pas arrivée, on affiche un message
  // d'attente (le réaffichage viendra automatiquement via setTaux).
  if (taux === null) {
    return <p>Chargement des taux de change...</p>
  }

  // Valeur dérivée : recalculée à chaque changement de somme ou de sens
  const resultat = (
    sens === 'EUR_VERS_USD' ? somme * taux : somme / taux
  ).toFixed(2)

  return (
    <div>
      <h3>Convertisseur €/$ (taux temps réel : {taux})</h3>

      <label>
        Somme à convertir :{' '}
        <input type="number"
               value={somme}
               onChange={(e) => setSomme(e.target.value)} />
      </label>

      <label>
        {' '}Sens :{' '}
        <select value={sens} onChange={(e) => setSens(e.target.value)}>
          <option value="EUR_VERS_USD">€ -&gt; $</option>
          <option value="USD_VERS_EUR">$ -&gt; €</option>
        </select>
      </label>

      <p>Résultat : <strong>{resultat} {sens === 'EUR_VERS_USD' ? '$' : '€'}</strong></p>
    </div>
  )
}

export default ConvertisseurEuroDollar_API
