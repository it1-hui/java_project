<template>
  <div class="page-card">
    <div class="toolbar">
      <el-select v-model="query.status" placeholder="状态" clearable style="width:140px"><el-option label="待审核" value="待审核"/><el-option label="已通过" value="已通过"/><el-option label="已拒绝" value="已拒绝"/></el-select>
      <el-button type="primary" @click="load">查询</el-button>
      <el-button type="success" @click="openDialog">预约教室</el-button>
    </div>
    <el-table :data="list" stripe>
      <el-table-column prop="reservationNo" label="预约编号" width="170" />
      <el-table-column prop="userName" label="预约人" />
      <el-table-column prop="userRole" label="角色" />
      <el-table-column label="教室"><template #default="s">{{ s.row.buildingName }} {{ s.row.roomNo }}</template></el-table-column>
      <el-table-column prop="reserveDate" label="日期" />
      <el-table-column label="节次"><template #default="s">第{{ s.row.startSection }}-{{ s.row.endSection }}节</template></el-table-column>
      <el-table-column prop="purpose" label="用途" />
      <el-table-column prop="status" label="状态" />
      <el-table-column label="操作" width="190"><template #default="s"><el-button v-if="user.role==='ADMIN' && s.row.status==='待审核'" size="small" type="success" @click="audit(s.row.id,'已通过')">通过</el-button><el-button v-if="user.role==='ADMIN' && s.row.status==='待审核'" size="small" type="danger" @click="audit(s.row.id,'已拒绝')">拒绝</el-button></template></el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" title="预约教室" width="620px">
      <el-form :model="form" label-width="90px">
        <el-form-item label="教室"><el-select v-model="form.classroomId" filterable style="width:100%"><el-option v-for="c in classrooms" :key="c.id" :label="`${c.buildingName} ${c.roomNo}`" :value="c.id" /></el-select></el-form-item>
        <el-form-item label="日期"><el-date-picker v-model="form.reserveDate" value-format="YYYY-MM-DD" type="date" style="width:100%" /></el-form-item>
        <el-row :gutter="12"><el-col :span="8"><el-form-item label="星期"><el-select v-model="form.weekday"><el-option v-for="i in 7" :key="i" :label="`周${weekText[i]}`" :value="i" /></el-select></el-form-item></el-col><el-col :span="8"><el-form-item label="开始"><el-input-number v-model="form.startSection" :min="1" :max="12" /></el-form-item></el-col><el-col :span="8"><el-form-item label="结束"><el-input-number v-model="form.endSection" :min="1" :max="12" /></el-form-item></el-col></el-row>
        <el-form-item label="人数"><el-input-number v-model="form.peopleCount" :min="1" /></el-form-item>
        <el-form-item label="用途"><el-input v-model="form.purpose" type="textarea" /></el-form-item>
      </el-form>
      <template #footer><div class="dialog-footer"><el-button @click="dialogVisible=false">取消</el-button><el-button type="primary" @click="submit">提交预约</el-button></div></template>
    </el-dialog>
  </div>
</template>
<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { listReservations, saveReservation, auditReservation } from '../api/reservation'
import { listClassrooms } from '../api/classroom'
const user = JSON.parse(localStorage.getItem('user') || '{}')
const weekText = {1:'一',2:'二',3:'三',4:'四',5:'五',6:'六',7:'日'}
const query = reactive({})
const list = ref([])
const classrooms = ref([])
const dialogVisible = ref(false)
const form = reactive({})
const load = async () => { list.value = await listReservations(user.role === 'ADMIN' ? query : { ...query, userId: user.userId }) }
const openDialog = () => { Object.assign(form, { userId:user.userId, userName:user.realName, userRole:user.role, classroomId:null, reserveDate:'', weekday:1, startSection:1, endSection:2, purpose:'自习/活动', peopleCount:1 }); dialogVisible.value = true }
const submit = async () => { await saveReservation(form); ElMessage.success('提交成功，等待审核'); dialogVisible.value=false; load() }
const audit = async (id,status) => { await auditReservation(id, { status, auditOpinion: status }); ElMessage.success('审核完成'); load() }
onMounted(async()=>{ classrooms.value = await listClassrooms({ status:'正常' }); load() })
</script>
