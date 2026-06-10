// POINT D'ENTRÉE de l'application React.
// 1) createRoot crée l'élément racine de l'arbre DOM VIRTUEL de React,
//    rattaché à la <div id="root"> de index.html
// 2) root.render(<App />) y monte le composant racine App
import React from 'react'
import ReactDOM from 'react-dom/client'
import App from './App.jsx'

ReactDOM.createRoot(document.getElementById('root')).render(
  // StrictMode : mode de développement qui détecte les mauvaises pratiques
  <React.StrictMode>
    <App />
  </React.StrictMode>,
)
