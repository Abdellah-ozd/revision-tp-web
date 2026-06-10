// Configuration Vite : on déclare juste le plugin React (gestion du JSX,
// rechargement à chaud...). Projet généré par : npm create vite@latest
import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

export default defineConfig({
  plugins: [react()],
})
