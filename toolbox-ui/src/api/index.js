import axios from 'axios'

/**
 * Axios 实例，所有 API 请求的基础配置。
 * {@code baseURL} 为 {@code /api}，由 Vite 开发服务器代理到后端。
 * 响应拦截器自动解析统一返回体 {@code {code, msg, data}}。
 */
const api = axios.create({
  baseURL: '/api',
  timeout: 10000
})

/** 响应拦截器：code 为 200 时直接返回 data 字段，否则抛出异常 */
api.interceptors.response.use(
  res => {
    const data = res.data
    if (data.code === 200) return data.data
    return Promise.reject(new Error(data.msg || '请求失败'))
  },
  err => Promise.reject(err)
)

export default api
