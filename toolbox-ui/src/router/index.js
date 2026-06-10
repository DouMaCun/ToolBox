import { createRouter, createWebHashHistory } from 'vue-router'

/** 路由配置：首页、VLC 设备管理、VLC 播放器 */
const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('../views/Home.vue')
  },
  {
    path: '/alspd-vlc',
    name: 'VlcHome',
    component: () => import('../views/alspd-vlc/DeviceManage.vue')
  },
  {
    path: '/alspd-vlc/player',
    name: 'VlcPlayer',
    component: () => import('../views/alspd-vlc/VideoPlayer.vue')
  }
]

/** 使用 Hash 模式，避免部署时因服务端未配置路径回退导致刷新 404 */
const router = createRouter({
  history: createWebHashHistory(),
  routes
})

export default router
