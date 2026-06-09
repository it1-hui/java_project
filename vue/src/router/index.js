import { createRouter, createWebHistory } from 'vue-router'
import Login from '../views/Login.vue'
import Layout from '../views/Layout.vue'
import Dashboard from '../views/Dashboard.vue'
import ClassroomList from '../views/ClassroomList.vue'
import ScheduleList from '../views/ScheduleList.vue'
import ScheduleSuggest from '../views/ScheduleSuggest.vue'
import UsageBrowser from '../views/UsageBrowser.vue'
import ReservationList from '../views/ReservationList.vue'
import UserList from '../views/UserList.vue'
import CourseAdjustList from '../views/CourseAdjustList.vue'

const routes = [
  { path: '/login', component: Login },
  {
    path: '/',
    component: Layout,
    redirect: '/dashboard',
    children: [
      { path: 'dashboard', component: Dashboard, meta: { title: '统计分析' } },
      { path: 'classrooms', component: ClassroomList, meta: { title: '教室管理' } },
      { path: 'schedules', component: ScheduleList, meta: { title: '课程安排' } },
      { path: 'suggest', component: ScheduleSuggest, meta: { title: '学期排课建议' } },
      { path: 'usage', component: UsageBrowser, meta: { title: '使用情况浏览' } },
      { path: 'reservations', component: ReservationList, meta: { title: '教室预约' } },
      { path: 'adjusts', component: CourseAdjustList, meta: { title: '课程调整' } },
      { path: 'users', component: UserList, meta: { title: '用户维护' } }
    ]
  }
]

const router = createRouter({ history: createWebHistory(), routes })

router.beforeEach((to, from, next) => {
  const user = localStorage.getItem('user')
  if (to.path !== '/login' && !user) next('/login')
  else next()
})

export default router
