import { createRouter, createWebHistory } from 'vue-router'
import ItemList from '../views/ItemList.vue'
import ItemCreate from '../views/ItemCreate.vue'
import ItemDetail from '../views/ItemDetail.vue'
import ItemEdit from '../views/ItemEdit.vue'

const routes = [
  {
    path: '/',
    name: 'Home',
    redirect: '/items'
  },
  {
    path: '/items',
    name: 'ItemList',
    component: ItemList
  },
  {
    path: '/items/create',
    name: 'ItemCreate',
    component: ItemCreate
  },
  {
    path: '/items/:id',
    name: 'ItemDetail',
    component: ItemDetail,
    props: true
  },
  {
    path: '/items/:id/edit',
    name: 'ItemEdit',
    component: ItemEdit,
    props: true
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
