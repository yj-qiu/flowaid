import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [vue()],
  server: {
    port: 5173,
    proxy: {
      '/files': 'http://localhost:8080',
      '/compiler': 'http://localhost:8080',
      '/versioning': 'http://localhost:8080'
    }
  }
})
