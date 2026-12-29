import { defineConfig } from 'vite';
const gateway = 'http://127.0.0.1:8080';
const proxy = { '/api': { target: gateway, changeOrigin: true } };
export default defineConfig({ server: { proxy, port: 5173, strictPort: true }, preview: { proxy, port: 4173, strictPort: true } });
