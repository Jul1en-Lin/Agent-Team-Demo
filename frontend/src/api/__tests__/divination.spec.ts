import { describe, it, expect, vi, beforeEach } from 'vitest'
import { performDivination, getAllCards } from '../divination'
import apiClient from '../client'

vi.mock('../client', () => ({
  default: {
    post: vi.fn(),
    get: vi.fn()
  }
}))

describe('Divination API', () => {
  beforeEach(() => {
    vi.clearAllMocks()
  })

  it('should perform divination successfully', async () => {
    const mockResult = {
      success: true,
      data: {
        card: {
          id: 'fool',
          name: '愚人',
          nameEn: 'The Fool',
          arcana: 'MAJOR' as const,
          number: 0,
          imageUrl: '/images/fool.jpg',
          keywords: ['beginnings']
        },
        position: 'UPRIGHT' as const,
        interpretation: {
          title: '正位 - 愚人',
          meaning: '新的开始',
          advice: '保持开放'
        },
        timestamp: new Date().toISOString()
      }
    }

    vi.mocked(apiClient.post).mockResolvedValue(mockResult)

    const result = await performDivination({ language: 'zh', questionType: 'general' })
    expect(result.card.id).toBe('fool')
    expect(apiClient.post).toHaveBeenCalledWith('/divination', {
      language: 'zh',
      questionType: 'general'
    })
  })

  it('should throw error when divination fails', async () => {
    vi.mocked(apiClient.post).mockResolvedValue({
      success: false,
      message: '服务异常'
    })

    await expect(
      performDivination({ language: 'zh', questionType: 'general' })
    ).rejects.toThrow('服务异常')
  })

  it('should get all cards', async () => {
    const mockCards = {
      success: true,
      data: [
        { id: 'fool', name: '愚人', nameEn: 'The Fool', arcana: 'MAJOR' as const, number: 0, imageUrl: '/images/fool.jpg', keywords: ['beginnings'] }
      ]
    }

    vi.mocked(apiClient.get).mockResolvedValue(mockCards)

    const cards = await getAllCards()
    expect(cards).toHaveLength(1)
    expect(cards[0].id).toBe('fool')
  })
})
