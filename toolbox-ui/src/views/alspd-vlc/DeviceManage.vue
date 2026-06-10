<template>
  <div class="device-manage">
    <div class="page-header">
      <div>
        <h2>VLC 设备管理</h2>
        <p class="desc">管理IPC摄像头设备，配置后可在播放器中查看实时画面</p>
      </div>
      <div class="header-actions">
        <button class="btn btn-primary" @click="openAdd">添加设备</button>
        <router-link to="/alspd-vlc/player" class="btn btn-outline">前往播放器</router-link>
      </div>
    </div>

    <div class="table-wrap" v-if="list.length > 0">
      <table>
        <thead>
          <tr>
            <th>序号</th>
            <th>设备名称</th>
            <th>RTSP地址</th>
            <th>状态</th>
            <th>备注</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="(item, i) in list" :key="item.id">
            <td>{{ i + 1 }}</td>
            <td>{{ item.name }}</td>
            <td class="url-cell">{{ item.rtspUrl }}</td>
            <td>
              <span :class="['tag', item.status === 1 ? 'tag-on' : 'tag-off']">
                {{ item.status === 1 ? '启用' : '停用' }}
              </span>
            </td>
            <td>{{ item.remark || '-' }}</td>
            <td class="actions">
              <button class="lnk" @click="openEdit(item)">编辑</button>
              <button class="lnk danger" @click="handleDelete(item.id)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="empty" v-else>
      <p>暂无设备，点击上方按钮添加</p>
    </div>

    <!-- 表单弹窗 -->
    <div class="modal-mask" v-if="formVisible" @click.self="formVisible = false">
      <div class="modal">
        <h3>{{ editId ? '编辑设备' : '添加设备' }}</h3>
        <form @submit.prevent="handleSubmit">
          <div class="field">
            <label>设备名称 <em>*</em></label>
            <input v-model="form.name" placeholder="如：大厅摄像头" required maxlength="100" />
          </div>
          <div class="field">
            <label>RTSP地址 <em>*</em></label>
            <input v-model="form.rtspUrl" placeholder="rtsp://..." required maxlength="500" />
          </div>
          <div class="field-row">
            <div class="field">
              <label>用户名</label>
              <input v-model="form.username" placeholder="选填" />
            </div>
            <div class="field">
              <label>密码</label>
              <input v-model="form.password" type="password" placeholder="选填" />
            </div>
          </div>
          <div class="field">
            <label>状态</label>
            <select v-model.number="form.status">
              <option :value="1">启用</option>
              <option :value="0">停用</option>
            </select>
          </div>
          <div class="field">
            <label>排序</label>
            <input v-model.number="form.sortOrder" type="number" placeholder="数字越小越靠前" />
          </div>
          <div class="field">
            <label>备注</label>
            <input v-model="form.remark" placeholder="选填" maxlength="500" />
          </div>
          <div class="modal-actions">
            <button type="button" class="btn" @click="formVisible = false">取消</button>
            <button type="submit" class="btn btn-primary">保存</button>
          </div>
        </form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getDeviceList, addDevice, updateDevice, deleteDevice } from '../../api/vlc'

/** 设备列表数据 */
const list = ref([])
/** 表单弹窗是否可见 */
const formVisible = ref(false)
/** 编辑状态下的设备 ID，null 表示新增模式 */
const editId = ref(null)
/** 表单双向绑定数据 */
const form = ref({})

/** 将表单重置为默认值，切换回新增模式 */
function resetForm() {
  form.value = { name: '', rtspUrl: '', username: '', password: '', status: 1, sortOrder: 0, remark: '' }
  editId.value = null
}

/** 打开新增设备弹窗，先重置表单再显示 */
function openAdd() {
  resetForm()
  formVisible.value = true
}

/** 打开编辑弹窗，将选中设备数据浅拷贝到表单并记录编辑 ID */
function openEdit(item) {
  form.value = { ...item }
  editId.value = item.id
  formVisible.value = true
}

/** 从后端获取设备列表并刷新表格 */
async function fetchList() {
  list.value = await getDeviceList()
}

/** 提交表单：根据 editId 判断新增还是更新，成功后关闭弹窗并刷新列表 */
async function handleSubmit() {
  if (editId.value) {
    await updateDevice({ ...form.value, id: editId.value })
  } else {
    await addDevice(form.value)
  }
  formVisible.value = false
  await fetchList()
}

/** 确认后删除设备，刷新列表 */
async function handleDelete(id) {
  if (!confirm('确定删除该设备？')) return
  await deleteDevice(id)
  await fetchList()
}

/** 组件挂载时加载设备列表 */
onMounted(fetchList)
</script>

<style scoped>
.device-manage { max-width: 960px; }

.page-header { display: flex; justify-content: space-between; align-items: flex-start; margin-bottom: 24px; }
.page-header h2 { font-size: 20px; font-weight: 700; color: #222; margin-bottom: 4px; }
.desc { font-size: 13px; color: #999; }
.header-actions { display: flex; gap: 8px; flex-shrink: 0; }

.btn {
  display: inline-flex; align-items: center; justify-content: center;
  padding: 0 16px; height: 36px; font-size: 13px; border-radius: 6px;
  background: #fff; color: #666; border: 1px solid #d9d9d9; transition: all .15s;
}
.btn:hover { border-color: #999; color: #333; }
.btn-primary { background: #333; color: #fff; border-color: #333; }
.btn-primary:hover { background: #555; border-color: #555; }
.btn-outline { color: #333; border-color: #333; }
.btn-outline:hover { background: #333; color: #fff; }

.table-wrap { background: #fff; border-radius: 8px; border: 1px solid #eee; overflow: hidden; }
table { width: 100%; border-collapse: collapse; font-size: 13px; }
th, td { padding: 12px 16px; text-align: left; border-bottom: 1px solid #f0f0f0; }
th { background: #fafafa; color: #666; font-weight: 500; font-size: 12px; }
.url-cell { max-width: 240px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; font-family: monospace; font-size: 12px; color: #888; }

.tag { display: inline-block; padding: 2px 8px; border-radius: 4px; font-size: 12px; }
.tag-on { background: #e8f5e9; color: #2e7d32; }
.tag-off { background: #f5f5f5; color: #999; }

.actions { white-space: nowrap; }
.lnk { background: none; font-size: 13px; color: #4a90d9; padding: 0 4px; }
.lnk:hover { text-decoration: underline; }
.lnk.danger { color: #e55; }

.empty { padding: 80px 0; text-align: center; color: #bbb; font-size: 14px; }

.modal-mask {
  position: fixed; inset: 0; background: rgba(0,0,0,.3); z-index: 200;
  display: flex; align-items: center; justify-content: center;
}
.modal { background: #fff; border-radius: 12px; padding: 28px; width: 480px; max-height: 80vh; overflow-y: auto; }
.modal h3 { font-size: 16px; font-weight: 600; margin-bottom: 20px; }

.field { margin-bottom: 16px; }
.field label { display: block; font-size: 13px; color: #666; margin-bottom: 4px; }
.field label em { color: #e55; font-style: normal; }
.field input, .field select { width: 100%; }
.field-row { display: flex; gap: 12px; }
.field-row .field { flex: 1; }

.modal-actions { display: flex; justify-content: flex-end; gap: 8px; margin-top: 8px; }
</style>
