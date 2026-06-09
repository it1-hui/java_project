<template>
  <div class="page-card">
    <div class="toolbar">
      <el-input v-model="query.semester" placeholder="学期" style="width:150px" />
      <el-input v-model="query.courseName" placeholder="课程名称" clearable style="width:160px" />
      <el-input v-model="query.teacherName" placeholder="授课教师" clearable style="width:160px" />
      <el-button type="primary" @click="load">查询</el-button>
      <el-button type="success" @click="openDialog()">新增课程安排</el-button>
    </div>
    <el-table :data="list" stripe>
      <el-table-column prop="semester" label="学期" />
      <el-table-column prop="courseNo" label="课程编号" />
      <el-table-column prop="courseName" label="课程名称" />
      <el-table-column prop="teacherName" label="教师" />
      <el-table-column prop="classNo" label="班级" />
      <el-table-column label="教室"><template #default="s">{{ s.row.buildingName }} {{ s.row.roomNo }}</template></el-table-column>
      <el-table-column label="时间"><template #default="s">周{{ weekText[s.row.weekday] }} 第{{ s.row.startSection }}-{{ s.row.endSection }}节</template></el-table-column>
      <el-table-column prop="studentCount" label="人数" />
      <el-table-column label="操作" width="170"><template #default="s"><el-button size="small" @click="openDialog(s.row)">编辑</el-button><el-button size="small" type="danger" @click="remove(s.row.id)">删除</el-button></template></el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" title="课程安排" width="680px">
      <el-form :model="form" label-width="90px">
        <el-row :gutter="12">
          <el-col :span="12"><el-form-item label="学期"><el-input v-model="form.semester" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="课程编号"><el-input v-model="form.courseNo" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="课程名称"><el-input v-model="form.courseName" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="教师"><el-input v-model="form.teacherName" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="班级"><el-input v-model="form.classNo" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="人数"><el-input-number v-model="form.studentCount" :min="1" style="width:100%" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="教室"><el-select v-model="form.classroomId" filterable style="width:100%"><el-option v-for="c in classrooms" :key="c.id" :label="`${c.buildingName} ${c.roomNo}`" :value="c.id" /></el-select></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="星期"><el-select v-model="form.weekday" style="width:100%"><el-option v-for="i in 7" :key="i" :label="`周${weekText[i]}`" :value="i" /></el-select></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="开始节次"><el-input-number v-model="form.startSection" :min="1" :max="12" style="width:100%" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="结束节次"><el-input-number v-model="form.endSection" :min="1" :max="12" style="width:100%" /></el-form-item></el-col>
        </el-row>
      </el-form>
      <template #footer><div class="dialog-footer"><el-button @click="dialogVisible=false">取消</el-button><el-button type="primary" @click="submit">保存</el-button></div></template>
    </el-dialog>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { listSchedules, saveSchedule, updateSchedule, deleteSchedule } from '../api/schedule'
import { listClassrooms } from '../api/classroom'
const weekText = {1:'一',2:'二',3:'三',4:'四',5:'五',6:'六',7:'日'}
const query = reactive({ semester: '2025-2026-1' })
const list = ref([])
const classrooms = ref([])
const dialogVisible = ref(false)
const form = reactive({})
const defaultForm = () => ({ semester:'2025-2026-1', courseNo:'', courseName:'', teacherName:'', classNo:'', classroomId:null, weekday:1, startSection:1, endSection:2, studentCount:50 })
const load = async () => { list.value = await listSchedules(query) }
const openDialog = row => { Object.assign(form, defaultForm(), row || {}); dialogVisible.value = true }
const submit = async () => { form.id ? await updateSchedule(form) : await saveSchedule(form); ElMessage.success('保存成功'); dialogVisible.value=false; load() }
const remove = id => ElMessageBox.confirm('确认删除该课程安排？').then(async()=>{ await deleteSchedule(id); ElMessage.success('删除成功'); load() })
onMounted(async()=>{ classrooms.value = await listClassrooms({ status: '正常' }); load() })
</script>
