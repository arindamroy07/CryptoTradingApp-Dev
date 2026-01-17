import path from "path"
import react from "@vitejs/plugin-react"
import { defineConfig } from "vite"

export default defineConfig({
  plugins: [react()],
  build: {
    // Increase size limit to 1000kb before warning
    chunkSizeWarningLimit: 1000,

    rollupOptions: {
      output: {
        manualChunks: {
          // Group major dependencies into vendor chunk
          vendor: ['react', 'react-dom', 'react-router-dom'],
          // Group UI components and utilities
          components: ['@radix-ui/react-toast', 'axios']
        }
      }
    }
  },
  resolve: {
    alias: {
      "@": path.resolve(__dirname, "./src"),
    },
  },
})
