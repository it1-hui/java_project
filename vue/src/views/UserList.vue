<template>
  <div class="page-card">
    <div class="toolbar"><el-input v-model="query.keyword" placeholder="用户名/姓名" style="width:180px" /><el-select v-model="query.role" clearable placeholder="角色" style="width:140px"><el-option label="管理员" value="ADMIN"/><el-option label="教师" value="TEACHER"/><el-option label="学生" value="STUDENT"/></el-select><el-button type="primary" @click="load">查询</el-button><el-button type="success" @click="openDialog">新增用户</el-button></div>
    <el-table :data="list" stripe><el-table-column prop="username" label="用户名"/><el-table-column prop="realName" label="姓名"/><el-table-column prop="role" label="角色"/><el-table-column prop="phone" label="电话"/><el-table-column prop="status" label="状态"><template #default="s">{{ s.row.status===1?'启用':'禁用' }}</template></el-table-column></el-table>
    <el-dialog v-model="dialogVisible" title="用户信息" width="520px"><el-form :model="form" label-width="80px"><el-form-item label="用户名"><el-input v-model="form.username"/></el-form-item><el-form-item label="密码"><el-input v-model="form.password"/></el-form-item><el-form-item label="姓名"><el-input v-model="form.realName"/></el-form-item><el-form-item label="角色"><el-select v-model="form.role" style="width:100%"><el-option label="管理员" value="ADMIN"/><el-option label="教师" value="TEACHER"/><el-option label="学生" value="STUDENT"/></el-select></el-form-item><el-form-item label="电话"><el-input v-model="form.phone"/></el-form-item></el-form><template #footer><el-button @click="dialogVisible=false">取消</el-button><el-button type="primary" @click="submit">保存</el-button></template></el-dialog>
  </div>
</template>
<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { listUsers, saveUser } from '../api/user'
const query = reactive({})
const list = ref([])
const dialogVisible = ref(false)
const form = reactive({})
const load = async()=>{ list.value = await listUsers(query) }
const openDialog = ()=>{ Object.assign(form,{ username:'', password:'123456', realName:'', role:'STUDENT', phone:'', status:1 }); dialogVisible.value=true }
const submit = async()=>{ await saveUser(form); ElMessage.success('保存成功'); dialogVisible.value=false; load() }
onMounted(load)
</script>
