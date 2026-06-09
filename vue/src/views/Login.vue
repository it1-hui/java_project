<template>
  <div class="login-page">
    <div class="login-left">
      <div class="brand">教室资源管理系统</div>
      <h1>让教室、课程、预约和统计统一管理</h1>
      <p>支持管理员、教师、学生三类角色，包含教室管理、课程安排、教室推荐、使用情况浏览和利用率统计分析。</p>
    </div>
    <div class="login-card">
      <h2>系统登录</h2>
      <el-form :model="form" size="large" @keyup.enter="handleLogin">
        <el-form-item>
          <el-input v-model="form.username" placeholder="用户名：admin / teacher / student" prefix-icon="User" />
        </el-form-item>
        <el-form-item>
          <el-input v-model="form.password" type="password" show-password placeholder="密码：123456" prefix-icon="Lock" />
        </el-form-item>
        <el-button type="primary" size="large" class="login-btn" @click="handleLogin">登录</el-button>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { login } from '../api/auth'

const router = useRouter()
const form = reactive({ username: 'admin', password: '123456' })

const handleLogin = async () => {
  const user = await login(form)
  localStorage.setItem('user', JSON.stringify(user))
  ElMessage.success('登录成功')
  router.push('/dashboard')
}
</script>

<style scoped>
.login-page { min-height: 100vh; display: grid; grid-template-columns: 1.2fr .8fr; background: radial-gradient(circle at 10% 20%, #d9ecff 0, transparent 25%), linear-gradient(135deg, #0f62fe, #1d4ed8 45%, #0f172a); }
.login-left { color: #fff; padding: 90px 80px; display: flex; flex-direction: column; justify-content: center; }
.brand { width: fit-content; padding: 8px 16px; border-radius: 999px; background: rgba(255,255,255,.16); margin-bottom: 24px; }
h1 { font-size: 48px; line-height: 1.2; max-width: 720px; margin: 0 0 20px; }
p { font-size: 18px; line-height: 1.9; color: rgba(255,255,255,.82); max-width: 660px; }
.login-card { align-self: center; justify-self: center; width: 410px; padding: 34px; background: rgba(255,255,255,.96); border-radius: 22px; box-shadow: 0 24px 80px rgba(0,0,0,.25); }
.login-card h2 { margin: 0 0 24px; font-size: 26px; }
.login-btn { width: 100%; }
@media (max-width: 900px) { .login-page { grid-template-columns: 1fr; } .login-left { display: none; } }
</style>
