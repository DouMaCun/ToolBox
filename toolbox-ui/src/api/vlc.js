import api from './index'

/** 获取 VLC 设备列表（按排序号升序、创建时间降序） */
export function getDeviceList() {
  return api.get('/vlc/device/list')
}

/** 根据 ID 获取单个 VLC 设备 */
export function getDevice(id) {
  return api.get('/vlc/device/' + id)
}

/** 新增 VLC 设备，请求体为设备 JSON */
export function addDevice(data) {
  return api.post('/vlc/device', data)
}

/** 更新 VLC 设备信息，根据 ID 匹配覆盖字段 */
export function updateDevice(data) {
  return api.put('/vlc/device', data)
}

/** 删除 VLC 设备（MyBatis-Plus 逻辑删除，标记 {@code is_deleted=1}） */
export function deleteDevice(id) {
  return api.delete('/vlc/device/' + id)
}
