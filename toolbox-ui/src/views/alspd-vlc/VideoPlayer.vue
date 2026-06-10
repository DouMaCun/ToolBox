<template>
  <div class="player-page">
    <div class="toolbar">
      <router-link to="/alspd-vlc" class="back">&larr; 设备管理</router-link>
      <div class="layout-switch">
        <button :class="{ active: layout === 1 }" @click="switchLayout(1)" title="单路">1</button>
        <button :class="{ active: layout === 4 }" @click="switchLayout(4)" title="四路">4</button>
      </div>
    </div>

    <div :class="['grid', 'grid-' + layout]">
      <div class="cell" v-for="slot in layout" :key="slot">
        <div class="cell-inner">
          <canvas :ref="el => canvasRefs[slot - 1] = el"
                  v-show="slots[slot - 1].deviceId"
                  class="video-canvas"></canvas>
          <div class="cell-placeholder" v-show="!slots[slot - 1].deviceId">
            <span>通道 {{ slot }}</span>
            <select v-model="slots[slot - 1].deviceId"
                    @change="startStream(slot)">
              <option :value="null" disabled>选择设备</option>
              <option v-for="d in devices" :key="d.id" :value="d.id">{{ d.name }}</option>
            </select>
          </div>
          <div class="cell-label" v-show="slots[slot - 1].deviceId">
            <span>{{ getDeviceName(slots[slot - 1].deviceId) }}</span>
            <button class="close-btn" @click="stopStream(slot)">&times;</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onBeforeUnmount, onMounted, nextTick } from 'vue'
import { getDeviceList } from '../../api/vlc'

/** 当前布局模式：1 为单路，4 为四宫格 */
const layout = ref(4)
/** 可用设备列表，从后端获取 */
const devices = ref([])
/** Canvas 引用数组，按通道 slot 索引存储对应 {@code <canvas>} DOM */
const canvasRefs = ref([])

/** 多通道槽位状态，每项包含 {@code deviceId} 和 JSMpeg {@code player} 实例 */
const slots = reactive(
  Array.from({ length: 4 }, () => ({ deviceId: null, player: null }))
)

/** 切换 1 路/4 路布局。切换为 1 路时自动关闭其余 3 路流。 */
function switchLayout(n) {
  layout.value = n
  if (n === 1) {
    for (let i = 1; i < 4; i++) stopStream(i + 1)
  }
}

/** 根据设备 ID 查找设备名称，未找到返回空字符串 */
function getDeviceName(id) {
  const d = devices.value.find(e => e.id === id)
  return d ? d.name : ''
}

/**
 * 启动指定通道的视频流。
 * 先停止该通道已有流，再通过 WebSocket 连接后端，由 JSMpeg 解码到 Canvas 渲染。
 */
async function startStream(slot) {
  const idx = slot - 1
  const deviceId = slots[idx].deviceId
  if (!deviceId) return

  stopStream(slot)
  await nextTick()

  const canvas = canvasRefs.value[idx]
  if (!canvas) return

  if (typeof JSMpeg === 'undefined') {
    console.error('JSMpeg library not loaded')
    return
  }

  const wsUrl = 'ws://' + location.host + '/ws/vlc/stream?deviceId=' + deviceId

  try {
    const player = new JSMpeg.Player(wsUrl, {
      canvas: canvas,
      autoplay: true,
      audio: false,
      loop: false,
      preserveDrawingBuffer: true
    })
    slots[idx].player = player
  } catch (e) {
    console.error('Failed to start stream:', e)
  }
}

/** 停止指定通道的视频流并销毁 JSMpeg player，重置设备选择 */
function stopStream(slot) {
  const idx = slot - 1
  const s = slots[idx]
  if (s.player) {
    try { s.player.destroy() } catch (e) {}
    s.player = null
  }
}

/** 挂载时加载设备列表，供通道选择下拉使用 */
onMounted(async () => {
  devices.value = await getDeviceList()
})

/** 组件销毁前停止所有 4 路视频流，释放 WebSocket 和 FFmpeg 资源 */
onBeforeUnmount(() => {
  for (let i = 1; i <= 4; i++) stopStream(i)
})
</script>

<style scoped>
.player-page { max-width: 100%; }

.toolbar {
  display: flex; align-items: center; justify-content: space-between;
  margin-bottom: 16px;
}

.back { font-size: 13px; color: #4a90d9; }
.back:hover { text-decoration: underline; }

.layout-switch { display: flex; gap: 4px; }
.layout-switch button {
  width: 36px; height: 32px; border-radius: 6px; font-size: 13px;
  background: #fff; color: #999; border: 1px solid #d9d9d9; transition: all .15s;
}
.layout-switch button.active { background: #333; color: #fff; border-color: #333; }

.grid { display: grid; gap: 8px; }
.grid-1 { grid-template-columns: 1fr; aspect-ratio: 16/9; }
.grid-4 { grid-template-columns: 1fr 1fr; }

.cell { background: #1a1a1a; border-radius: 8px; overflow: hidden; }
.grid-4 .cell { aspect-ratio: 16/9; }

.cell-inner { position: relative; width: 100%; height: 100%; }

.video-canvas { width: 100%; height: 100%; display: block; object-fit: contain; }

.cell-placeholder {
  position: absolute; inset: 0;
  display: flex; flex-direction: column; align-items: center; justify-content: center; gap: 12px;
  color: #666;
}
.cell-placeholder span { font-size: 13px; }
.cell-placeholder select {
  background: #333; color: #ccc; border-color: #555; max-width: 180px;
}

.cell-label {
  position: absolute; top: 0; left: 0; right: 0;
  display: flex; align-items: center; justify-content: space-between;
  padding: 6px 10px;
  background: linear-gradient(180deg, rgba(0,0,0,.6), transparent);
  color: #fff; font-size: 12px;
}
.close-btn { background: none; color: #fff; font-size: 18px; padding: 0 4px; opacity: .7; }
.close-btn:hover { opacity: 1; }
</style>
