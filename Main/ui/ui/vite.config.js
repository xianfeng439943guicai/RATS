import { fileURLToPath, URL } from 'node:url'

import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import vueDevTools from 'vite-plugin-vue-devtools'

// https://vite.dev/config/
export default defineConfig({
  server:{
    host:'0.0.0.0',
    port:5173,
    open:true,
    hmr:{
      overlay:false
    },
    proxy: {
      '/api1': { // 为所有以 /api 开头的请求设置代理
        target: 'http://localhost:8090/message/selectAll', // 后端API地址
        changeOrigin: true,
        rewrite: (path) => path.replace(/^\/api1/, '') // 重写路径，可选
      },
      '/api2': {
        target: 'http://localhost:8090/message/insert',

        rewrite: (path) => path.replace(/^\/api2/, '')
      },
      '/api3': {
        target: 'http://localhost:8090/message/delete',
        changeOrigin: false,
        rewrite: (path) => path.replace(/^\/api3/, '')
      }
      ,
      '/api4': {
        target: 'http://localhost:8090/message/upload',
        changeOrigin: false,
        rewrite: (path) => path.replace(/^\/api4/, '')
      },
      '/api5': {
        target: 'http://localhost:8090/message/download',
        rewrite: (path) => path.replace(/^\/api5/, '')
      },
      '/ws': {
        target: 'http://localhost:8090/websocket',
        changeOrigin: true,
        secure: false,
        // 【关键】增加超时时间，避免因为后端处理慢导致 Vite 主动断开
        timeout: 10000, // 10秒
        proxyTimeout: 10000,
        // 如果是 WebSocket 问题，确保 ws 选项开启
        ws: true,
        rewriteWsOrigin:true,
        rewrite: (path) => path.replace(/^\/ws/, '')
      }
      ,
    }


  },
  plugins: [
    vue(),
    vueDevTools(),
  ],
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url))
    },
  },
})
