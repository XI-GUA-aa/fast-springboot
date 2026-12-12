import { createRouter, createWebHistory } from 'vue-router'
import Layout from '@/views/layout/index.vue'

// 无需登录即可访问的基础路由
export const constantRouters = [
  {
    path: '/',
    component: Layout,
    // 访问根路径时跳转到首页路由
    redirect: '/index',
    children: [
      {
        path: 'index',
        name: 'Index',
        meta: { title: '首页' },
        // 后续创建首页组件后，在这里添加 component
      },
    ],
  },

  {
    path: '/login',
    component: () => import('@/views/login.vue'),
    hidden: true,
  },
  {
    path: '/register',
    component: () => import('@/views/register.vue'),
    hidden: true,
  },
  {
    path:'/user',
    component: Layout,
    hidden:true,
    children:[
      {
        path: 'profile',
        component: () => import('@/views/system/user/profile'),
        name:'Profile',
        meta:{title:'个人中心'}

      }
    ]



  },
]

// 创建路由器实例
const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: constantRouters,

  // 路由切换时恢复滚动位置；没有历史位置时回到页面顶部
  scrollBehavior(to, from, savedPosition) {
    if (savedPosition) {
      return savedPosition
    }

    return { top: 0 }
  },
})

export default router
