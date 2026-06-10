// EXERCICE 4 (suite) : accueil multilingue avec useState.
//
// Le sujet impose :
//  - une Map/Dictionnaire {fr: ..., en: ...} pour stocker les messages
//  - le hook useState pour la langue choisie
//  - deux cases à cocher (checkbox) pour choisir la langue
import { useState } from 'react'

function AccueilMultiLingues() {

  // Dictionnaire des traductions : la CLÉ est le code langue
  const messages = { fr: 'Bonjour à tous !', en: 'Hello everyone!' }

  // État : la langue courante (initialisée au français)
  const [langue, setLangue] = useState('fr')

  return (
    <div>
      {/* L'accès dictionnaire messages[langue] sélectionne la traduction.
          Quand setLangue change l'état, React réaffiche avec le bon texte. */}
      <h3>{messages[langue]}</h3>

      <label>
        {/* checked={...} : la case est cochée si la langue correspond
            -> les 2 cases sont mutuellement exclusives */}
        <input type="checkbox"
               checked={langue === 'fr'}
               onChange={() => setLangue('fr')} />
        Français
      </label>

      <label>
        <input type="checkbox"
               checked={langue === 'en'}
               onChange={() => setLangue('en')} />
        English
      </label>
    </div>
  )
}

export default AccueilMultiLingues
