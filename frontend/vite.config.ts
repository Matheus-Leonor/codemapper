import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

export default defineConfig({
  plugins: [react()],
  base: './', // Caminhos relativos para Electron
  server: {
    port: 5173,
    strictPort: true
  },
  build: {
    // Configurações específicas para Electron
    outDir: 'dist',
    rollupOptions: {
      // Remove hashing para facilitar carregamento no Electron
      output: {
        entryFileNames: 'assets/[name].js',
        chunkFileNames: 'assets/[name].js',
        assetFileNames: 'assets/[name].[ext]'
      }
    }
  }
})