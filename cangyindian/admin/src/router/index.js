import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    redirect: '/login'
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    path: '/admin',
    name: 'Layout',
    component: () => import('../views/Layout.vue'),
    children: [
      { path: 'dashboard', name: 'Dashboard', component: () => import('../views/Dashboard.vue') },
      { path: 'dish', name: 'Dish', component: () => import('../views/Dish.vue') },
      { path: 'category', name: 'Category', component: () => import('../views/Category.vue') },
      { path: 'table', name: 'Table', component: () => import('../views/Table.vue') },
      { path: 'order', name: 'Order', component: () => import('../views/Order.vue') },
      { path: 'user', name: 'User', component: () => import('../views/User.vue') },
      { path: 'report', name: 'Report', component: () => import('../views/Report.vue') }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  if (to.path === '/login') {
    next()
  } else {
    const token = localStorage.getItem('token')
    if (token) {
      next()
    } else {
      next('/login')
    }
  }
})

export default router