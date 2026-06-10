// EXERCICE 3 (suite) : affichage d'une LISTE de messages d'actualités.
//
// Les messages sont des objets JSON { type, texte } stockés dans un tableau.
// On génère le HTML avec tableau.map(...) : c'est LE pattern React pour
// afficher des listes (l'équivalent du c:forEach de JSTL !).

function Actualites() {

  // Le tableau de messages : 2 types possibles -> "information" ou "alerte"
  const messages = [
    { type: 'information', texte: 'Les notes du QCM sont disponibles.' },
    { type: 'alerte', texte: 'TP noté demain : révisez les Servlets !' },
    { type: 'information', texte: 'La salle de TP change : rendez-vous en B204.' },
    { type: 'alerte', texte: 'Pensez à pousser votre code sur GitHub avant minuit.' },
  ]

  return (
    <div>
      <h3>Actualités</h3>
      <ul>
        {/* map transforme chaque objet message en élément JSX <li>.
            - key : identifiant unique OBLIGATOIRE pour que React optimise
              le réaffichage des listes (ici l'indice suffit, liste statique)
            - couleur selon le type : bleu pour info, rouge pour alerte */}
        {messages.map((message, indice) => (
          <li key={indice}
              style={{ color: message.type === 'alerte' ? 'red' : 'blue' }}>
            {message.texte}
          </li>
        ))}
      </ul>
    </div>
  )
}

export default Actualites
