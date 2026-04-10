export interface Card {
  id: string
  name: string
  nameEn: string
  arcana: 'MAJOR' | 'MINOR'
  number: number
  imageUrl: string
  keywords: string[]
}

export interface Interpretation {
  title: string
  meaning: string
  advice: string
}

export interface DivinationResult {
  card: Card
  position: 'UPRIGHT' | 'REVERSED'
  interpretation: Interpretation
  timestamp: string
}

export interface DivinationRequest {
  language: string
  questionType: string
}

export interface ApiResponse<T> {
  success: boolean
  data: T
  errorCode?: string
  message?: string
}
