import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [vue()],
  server: {
    port: 50003,
    proxy: {
      '/api': {
        target: 'http://localhost:60003',
        changeOrigin: true
      },
      '/ws': {
        target: 'ws://localhost:60003',
        ws: true
      }
    }
  }
})
