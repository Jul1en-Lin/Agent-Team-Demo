import { describe, it, expect, vi } from 'vitest'
import { mount } from '@vue/test-utils'
import CardDeck from '../CardDeck.vue'

describe('CardDeck', () => {
  it('renders deck with 5 cards', () => {
    const wrapper = mount(CardDeck, {
      props: {
        isShuffling: false
      }
    })
    const cards = wrapper.findAll('.deck-card')
    expect(cards.length).toBe(5)
  })

  it('shows shuffle label when not shuffling', () => {
    const wrapper = mount(CardDeck, {
      props: {
        isShuffling: false
      }
    })
    expect(wrapper.text()).toContain('点击开始洗牌')
  })

  it('shows shuffling label when isShuffling is true', () => {
    const wrapper = mount(CardDeck, {
      props: {
        isShuffling: true
      }
    })
    expect(wrapper.text()).toContain('洗牌中')
  })

  it('emits shuffle event when clicked', async () => {
    const wrapper = mount(CardDeck, {
      props: {
        isShuffling: false
      }
    })
    await wrapper.trigger('click')
    expect(wrapper.emitted('shuffle')).toBeTruthy()
    expect(wrapper.emitted('shuffle')!.length).toBe(1)
  })

  it('does not emit shuffle event when already shuffling', async () => {
    const wrapper = mount(CardDeck, {
      props: {
        isShuffling: true
      }
    })
    await wrapper.trigger('click')
    expect(wrapper.emitted('shuffle')).toBeFalsy()
  })
})
