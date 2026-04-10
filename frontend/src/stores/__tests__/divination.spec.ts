import { describe, it, expect, beforeEach } from 'vitest'
import { setActivePinia, createPinia } from 'pinia'
import { useDivinationStore } from '../divination'

describe('Divination Store', () => {
  beforeEach(() => {
    setActivePinia(createPinia())
  })

  it('should have default values', () => {
    const store = useDivinationStore()
    expect(store.language).toBe('zh')
    expect(store.questionType).toBe('general')
    expect(store.result).toBeNull()
    expect(store.isLoading).toBe(false)
    expect(store.error).toBeNull()
  })

  it('should update language', () => {
    const store = useDivinationStore()
    store.setLanguage('en')
    expect(store.language).toBe('en')
  })

  it('should update question type', () => {
    const store = useDivinationStore()
    store.setQuestionType('love')
    expect(store.questionType).toBe('love')
  })

  it('should set and clear result', () => {
    const store = useDivinationStore()
    const mockResult = {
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

    store.setResult(mockResult)
    expect(store.result).toEqual(mockResult)
    expect(store.hasResult).toBe(true)

    store.clearResult()
    expect(store.result).toBeNull()
    expect(store.hasResult).toBe(false)
  })

  it('should detect reversed position', () => {
    const store = useDivinationStore()
    store.setResult({
      card: {
        id: 'fool',
        name: '愚人',
        nameEn: 'The Fool',
        arcana: 'MAJOR' as const,
        number: 0,
        imageUrl: '/images/fool.jpg',
        keywords: ['beginnings']
      },
      position: 'REVERSED' as const,
      interpretation: {
        title: '逆位 - 愚人',
        meaning: '鲁莽行事',
        advice: '谨慎思考'
      },
      timestamp: new Date().toISOString()
    })
    expect(store.isReversed).toBe(true)
  })
})
