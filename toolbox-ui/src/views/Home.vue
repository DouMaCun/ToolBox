<template>
  <div class="home">
    <h1 class="title">百宝箱</h1>
    <p class="subtitle">日常开发工具集</p>
    <div class="module-grid">
      <router-link to="/alspd-vlc" class="module-card">
        <div class="card-icon">
          <svg width="32" height="32" viewBox="0 0 24 24" fill="none" stroke="#4a90d9" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round">
            <polygon points="23 7 16 12 23 17 23 7"/>
            <rect x="1" y="5" width="15" height="14" rx="2" ry="2"/>
          </svg>
        </div>
        <div class="card-title">VLC 视频播放</div>
        <div class="card-desc">简易IPC播放器，最大4路同时播放</div>
      </router-link>
    </div>
  </div>
</template>

<script setup>
/** 首页模块导航：卡片式列出所有可用工具模块的入口。当前仅含 VLC 视频播放模块。 */
</script>

<style scoped>
.home { padding-top: 48px; }

.title { font-size: 28px; font-weight: 700; color: #222; margin-bottom: 4px; }
.subtitle { font-size: 14px; color: #999; margin-bottom: 40px; }

.module-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(240px, 1fr)); gap: 16px; }

.module-card {
  display: block;
  padding: 24px;
  background: #fff;
  border-radius: 8px;
  border: 1px solid #eee;
  transition: box-shadow .2s, transform .2s;
}

.module-card:hover {
  box-shadow: 0 4px 16px rgba(0,0,0,.06);
  transform: translateY(-2px);
}

.card-icon { margin-bottom: 16px; }
.card-title { font-size: 16px; font-weight: 600; color: #333; margin-bottom: 6px; }
.card-desc { font-size: 13px; color: #999; line-height: 1.5; }
</style>
