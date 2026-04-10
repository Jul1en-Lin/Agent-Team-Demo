import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import type { DivinationResult } from '@/types'

export const useDivinationStore = defineStore('divination', () => {
  // State
  const language = ref('zh')
  const questionType = ref('general')
  const result = ref<DivinationResult | null>(null)
  const isLoading = ref(false)
  const error = ref<string | null>(null)

  // Getters
  const hasResult = computed(() => result.value !== null)
  const cardName = computed(() => {
    if (!result.value) return ''
    return language.value === 'zh'
      ? result.value.card.name
      : result.value.card.nameEn
  })
  const isReversed = computed(() =>
    result.value?.position === 'REVERSED'
  )

  // Actions
  const setLanguage = (lang: string) => {
    language.value = lang
  }

  const setQuestionType = (type: string) => {
    questionType.value = type
  }

  const setResult = (newResult: DivinationResult) => {
    result.value = newResult
    error.value = null
  }

  const setError = (msg: string) => {
    error.value = msg
    result.value = null
  }

  const clearResult = () => {
    result.value = null
    error.value = null
  }

  const setLoading = (loading: boolean) => {
    isLoading.value = loading
  }

  return {
    language,
    questionType,
    result,
    isLoading,
    error,
    hasResult,
    cardName,
    isReversed,
    setLanguage,
    setQuestionType,
    setResult,
    setError,
    clearResult,
    setLoading
  }
})
