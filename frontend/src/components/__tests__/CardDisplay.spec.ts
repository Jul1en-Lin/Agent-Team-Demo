import { describe, it, expect } from 'vitest'
import { mount } from '@vue/test-utils'
import CardDisplay from '../CardDisplay.vue'
import type { Card } from '@/types'

describe('CardDisplay', () => {
  const mockCard: Card = {
    id: 'fool',
    name: '愚人',
    nameEn: 'The Fool',
    arcana: 'MAJOR',
    number: 0,
    imageUrl: '/images/fool.jpg',
    keywords: ['开端', '自由', '冒险']
  }

  it('renders card name in Chinese when language is zh', () => {
    const wrapper = mount(CardDisplay, {
      props: {
        card: mockCard,
        position: 'UPRIGHT',
        language: 'zh'
      }
    })
    expect(wrapper.text()).toContain('愚人')
    expect(wrapper.text()).toContain('正位')
  })

  it('renders card name in English when language is en', () => {
    const wrapper = mount(CardDisplay, {
      props: {
        card: mockCard,
        position: 'UPRIGHT',
        language: 'en'
      }
    })
    expect(wrapper.text()).toContain('The Fool')
    expect(wrapper.text()).toContain('Upright')
  })

  it('shows reversed badge when position is reversed', () => {
    const wrapper = mount(CardDisplay, {
      props: {
        card: mockCard,
        position: 'REVERSED',
        language: 'zh'
      }
    })
    expect(wrapper.text()).toContain('逆位')
  })

  it('displays keywords', () => {
    const wrapper = mount(CardDisplay, {
      props: {
        card: mockCard,
        position: 'UPRIGHT',
        language: 'zh'
      }
    })
    expect(wrapper.text()).toContain('开端')
    expect(wrapper.text()).toContain('自由')
    expect(wrapper.text()).toContain('冒险')
  })
})
