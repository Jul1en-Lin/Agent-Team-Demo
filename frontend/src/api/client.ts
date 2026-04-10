import axios from 'axios'
import type { ApiResponse } from '@/types'

const apiClient = axios.create({
  baseURL: '/api/v1',
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json'
  }
})

apiClient.interceptors.response.use(
  (response) => response.data,
  (error) => {
    const message = error.response?.data?.message || '网络错误，请稍后重试'
    return Promise.reject(new Error(message))
  }
)

export default apiClient
