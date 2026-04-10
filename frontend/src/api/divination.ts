import apiClient from './client'
import type { ApiResponse, DivinationRequest, DivinationResult, Card } from '@/types'

export const performDivination = async (
  request: DivinationRequest
): Promise<DivinationResult> => {
  const response = await apiClient.post<ApiResponse<DivinationResult>>(
    '/divination',
    request
  )
  if (!response.success) {
    throw new Error(response.message || '占卜失败')
  }
  return response.data
}

export const getAllCards = async (): Promise<Card[]> => {
  const response = await apiClient.get<ApiResponse<Card[]>>('/cards')
  if (!response.success) {
    throw new Error(response.message || '获取牌组失败')
  }
  return response.data
}

export const getCardById = async (id: string): Promise<Card> => {
  const response = await apiClient.get<ApiResponse<Card>>(`/cards/${id}`)
  if (!response.success) {
    throw new Error(response.message || '获取牌面失败')
  }
  return response.data
}
