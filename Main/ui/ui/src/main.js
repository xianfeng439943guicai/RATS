import './assets/main.css'

import { createApp } from 'vue'
import App from './index.vue'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import message from './components/message.vue'
import router from './router/index.js';

//createApp(App).mount('#app')
const app=createApp(App)
app.use(ElementPlus)
app.use(router)
//app.config.productionTip=false
app.mount('#app')
