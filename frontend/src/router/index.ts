import { createRouter, createWebHistory } from 'vue-router'
import DisclaimerView from '@/views/DisclaimerView.vue'
import GuideView from '@/views/GuideView.vue'
import PreparationView from '@/views/PreparationView.vue'
import DivinationView from '@/views/DivinationView.vue'
import ResultView from '@/views/ResultView.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path: '/',
      name: 'disclaimer',
      component: DisclaimerView
    },
    {
      path: '/guide',
      name: 'guide',
      component: GuideView
    },
    {
      path: '/preparation',
      name: 'preparation',
      component: PreparationView
    },
    {
      path: '/divination',
      name: 'divination',
      component: DivinationView
    },
    {
      path: '/result',
      name: 'result',
      component: ResultView
    }
  ]
})

export default router
