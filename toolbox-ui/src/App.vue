<template>
  <div class="app">
    <header class="app-header">
      <router-link to="/" class="logo">ToolBox</router-link>
      <nav class="nav-links">
        <router-link to="/alspd-vlc">VLC播放器</router-link>
      </nav>
    </header>
    <main class="app-main">
      <router-view />
    </main>
  </div>
</template>

<script setup>
/** 根组件：顶部导航栏 + 主内容区 {@code router-view}。页面级路由切换在此发生。 */
</script>

<style scoped>
.app { min-height: 100vh; display: flex; flex-direction: column; }

.app-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  height: 48px;
  background: #fff;
  border-bottom: 1px solid #eee;
  position: sticky;
  top: 0;
  z-index: 100;
}

.logo { font-size: 18px; font-weight: 700; color: #333; letter-spacing: -0.5px; }

.nav-links { display: flex; gap: 24px; }
.nav-links a { font-size: 14px; color: #666; transition: color .2s; }
.nav-links a:hover, .nav-links a.router-link-active { color: #333; }

.app-main { flex: 1; padding: 24px; max-width: 1200px; width: 100%; margin: 0 auto; }
</style>
