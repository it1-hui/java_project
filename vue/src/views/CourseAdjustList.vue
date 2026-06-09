<template>
  <div class="page-card">
    <div class="toolbar">
      <el-select v-model="query.status" clearable placeholder="状态" style="width:140px"><el-option label="待审核" value="待审核"/><el-option label="已通过" value="已通过"/><el-option label="已拒绝" value="已拒绝"/></el-select>
      <el-button type="primary" @click="load">查询</el-button>
      <el-button v-if="user.role !== 'STUDENT'" type="success" @click="openDialog">课程调整申请</el-button>
    </div>
    <el-table :data="list" stripe>
      <el-table-column prop="teacherName" label="申请教师" />
      <el-table-column prop="courseName" label="课程" />
      <el-table-column prop="classNo" label="班级" />
      <el-table-column label="原安排" min-width="180"><template #default="s">{{ s.row.oldBuildingName }} {{ s.row.oldRoomNo }}，周{{ weekText[s.row.oldWeekday] }} 第{{ s.row.oldStartSection }}-{{ s.row.oldEndSection }}节</template></el-table-column>
      <el-table-column label="新安排" min-width="180"><template #default="s">{{ s.row.newBuildingName }} {{ s.row.newRoomNo }}，周{{ weekText[s.row.newWeekday] }} 第{{ s.row.newStartSection }}-{{ s.row.newEndSection }}节</template></el-table-column>
      <el-table-column prop="reason" label="原因" />
      <el-table-column prop="status" label="状态" width="100" />
      <el-table-column label="操作" width="170"><template #default="s"><el-button v-if="user.role==='ADMIN' && s.row.status==='待审核'" size="small" type="success" @click="audit(s.row.id,'已通过')">通过</el-button><el-button v-if="user.role==='ADMIN' && s.row.status==='待审核'" size="small" type="danger" @click="audit(s.row.id,'已拒绝')">拒绝</el-button></template></el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" title="课程调整申请" width="680px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="选择课程"><el-select v-model="form.scheduleId" filterable style="width:100%"><el-option v-for="s in schedules" :key="s.id" :label="`${s.courseName} / ${s.classNo} / ${s.buildingName}${s.roomNo} / 周${weekText[s.weekday]}第${s.startSection}-${s.endSection}节`" :value="s.id" /></el-select></el-form-item>
        <el-form-item label="新教室"><el-select v-model="form.newClassroomId" filterable style="width:100%"><el-option v-for="c in classrooms" :key="c.id" :label="`${c.buildingName} ${c.roomNo}`" :value="c.id" /></el-select></el-form-item>
        <el-row :gutter="12"><el-col :span="8"><el-form-item label="新星期"><el-select v-model="form.newWeekday"><el-option v-for="i in 7" :key="i" :label="`周${weekText[i]}`" :value="i" /></el-select></el-form-item></el-col><el-col :span="8"><el-form-item label="开始"><el-input-number v-model="form.newStartSection" :min="1" :max="12" /></el-form-item></el-col><el-col :span="8"><el-form-item label="结束"><el-input-number v-model="form.newEndSection" :min="1" :max="12" /></el-form-item></el-col></el-row>
        <el-form-item label="调整原因"><el-input v-model="form.reason" type="textarea" /></el-form-item>
      </el-form>
      <template #footer><el-button @click="dialogVisible=false">取消</el-button><el-button type="primary" @click="submit">提交</el-button></template>
    </el-dialog>
  </div>
</template>
<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { listAdjusts, saveAdjust, auditAdjust } from '../api/adjust'
import { listSchedules } from '../api/schedule'
import { listClassrooms } from '../api/classroom'
const user = JSON.parse(localStorage.getItem('user') || '{}')
const weekText = {1:'一',2:'二',3:'三',4:'四',5:'五',6:'六',7:'日'}
const query = reactive({})
const list = ref([])
const schedules = ref([])
const classrooms = ref([])
const dialogVisible = ref(false)
const form = reactive({})
const load = async()=>{ list.value = await listAdjusts(user.role==='TEACHER' ? { ...query, teacherName:user.realName } : query) }
const openDialog = async()=>{ schedules.value = await listSchedules(user.role==='TEACHER'?{ teacherName:user.realName, semester:'2025-2026-1' }:{ semester:'2025-2026-1' }); Object.assign(form,{ scheduleId:null, newClassroomId:null, newWeekday:1, newStartSection:1, newEndSection:2, reason:'教学需要调整教室或上课时间' }); dialogVisible.value=true }
const submit = async()=>{ await saveAdjust(form); ElMessage.success('提交成功，等待管理员审核'); dialogVisible.value=false; load() }
const audit = async(id,status)=>{ await auditAdjust(id,{ status, auditOpinion:status }); ElMessage.success('审核完成'); load() }
onMounted(async()=>{ classrooms.value = await listClassrooms({ status:'正常' }); load() })
</script>
