import { defineConfig } from 'vitest/config'
export default defineConfig({
  test: { environment: 'jsdom', include: ['src/App.test.jsx'], testTimeout: 30000, hookTimeout: 30000, clearMocks: true, restoreMocks: true },
  server: { proxy: { '/api': { target: 'http://127.0.0.1:8022', changeOrigin: true, rewrite: path => path.replace(/^\/api/, '') } } },
})
