import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import './assets/styles/global.css'

/**
 * 创建 Vue 应用实例并挂载。
 * 注册 Vue Router 后将应用渲染到 {@code #app} DOM 容器。
 */
const app = createApp(App)
app.use(router)
app.mount('#app')
