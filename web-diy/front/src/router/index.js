import Vue from 'vue'
import VueRouter from 'vue-router'
import Editor from '../views/Editor.vue'
import Templates from '../views/Templates.vue'
import Works from '../views/Works.vue'

Vue.use(VueRouter)

// 与原站 hash 约定保持一致：#2 主编辑、#3 模板选择
const routes = [
  { path: '/', redirect: '/2' },
  { path: '/2', name: 'editor', component: Editor },
  { path: '/3', name: 'templates', component: Templates },
  { path: '/works', name: 'works', component: Works },
  { path: '*', redirect: '/2' }
]

export default new VueRouter({
  mode: 'hash',
  routes
})
