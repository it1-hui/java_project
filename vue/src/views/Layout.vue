<template>
  <el-container class="layout">
    <el-aside width="240px" class="aside">
      <div class="logo">教室资源管理</div>
      <el-menu router :default-active="route.path" background-color="#101828" text-color="#d0d5dd" active-text-color="#ffffff">
        <el-menu-item index="/dashboard"><el-icon><DataAnalysis /></el-icon><span>统计分析</span></el-menu-item>
        <el-menu-item index="/classrooms"><el-icon><OfficeBuilding /></el-icon><span>教室管理</span></el-menu-item>
        <el-menu-item index="/schedules"><el-icon><Calendar /></el-icon><span>课程安排</span></el-menu-item>
        <el-menu-item index="/suggest"><el-icon><MagicStick /></el-icon><span>排课建议</span></el-menu-item>
        <el-menu-item index="/usage"><el-icon><Grid /></el-icon><span>使用情况</span></el-menu-item>
        <el-menu-item index="/reservations"><el-icon><Tickets /></el-icon><span>教室预约</span></el-menu-item>
        <el-menu-item v-if="user.role !== 'STUDENT'" index="/adjusts"><el-icon><Edit /></el-icon><span>课程调整</span></el-menu-item>
        <el-menu-item v-if="user.role === 'ADMIN'" index="/users"><el-icon><Setting /></el-icon><span>系统维护</span></el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header class="header">
        <div>
          <h2>{{ route.meta.title || '教室资源管理系统' }}</h2>
          <span>当前用户：{{ user.realName }}（{{ roleText[user.role] }}）</span>
        </div>
        <el-button @click="logout">退出登录</el-button>
      </el-header>
      <el-main class="main"><router-view /></el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { useRoute, useRouter } from 'vue-router'

const route = useRoute()
const router = useRouter()
const user = JSON.parse(localStorage.getItem('user') || '{}')
const roleText = { ADMIN: '管理员', TEACHER: '教师', STUDENT: '学生' }
const logout = () => {
  localStorage.removeItem('user')
  router.push('/login')
}
</script>

<style scoped>
.layout { min-height: 100vh; }
.aside { background: #101828; box-shadow: 6px 0 30px rgba(16, 24, 40, .12); }
.logo { height: 64px; display: flex; align-items: center; padding-left: 22px; color: #fff; font-size: 20px; font-weight: 700; letter-spacing: 1px; }
.header { height: 72px; background: #fff; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #edf2f7; box-shadow: 0 6px 20px rgba(16, 24, 40, .04); }
.header h2 { margin: 0 0 4px; font-size: 22px; }
.header span { color: #667085; font-size: 14px; }
.main { padding: 20px; }
:deep(.el-menu) { border-right: none; }
:deep(.el-menu-item.is-active) { background: #1d4ed8; }
</style>
