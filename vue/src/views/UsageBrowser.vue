<template>
  <div class="page-card">
    <div class="toolbar">
      <el-input v-model="query.semester" placeholder="学期" style="width:150px" />
      <el-select v-model="query.weekday" placeholder="星期" clearable style="width:130px"><el-option v-for="i in 7" :key="i" :label="`周${weekText[i]}`" :value="i" /></el-select>
      <el-input-number v-model="query.startSection" :min="1" :max="12" placeholder="开始节次" />
      <el-input-number v-model="query.endSection" :min="1" :max="12" placeholder="结束节次" />
      <el-button type="primary" @click="load">查询使用情况</el-button>
    </div>
    <el-alert type="info" show-icon :closable="false" title="该页面用于浏览某学期、某星期、某节次的课程占用情况。未出现在表格中的正常教室，可在教室管理或排课建议页面继续筛选。" />
    <el-table :data="list" stripe style="margin-top:16px">
      <el-table-column prop="courseName" label="课程" />
      <el-table-column prop="teacherName" label="教师" />
      <el-table-column prop="classNo" label="班级" />
      <el-table-column label="教室"><template #default="s">{{ s.row.buildingName }} {{ s.row.roomNo }}</template></el-table-column>
      <el-table-column label="时间"><template #default="s">周{{ weekText[s.row.weekday] }} 第{{ s.row.startSection }}-{{ s.row.endSection }}节</template></el-table-column>
    </el-table>
  </div>
</template>
<script setup>
import { onMounted, reactive, ref } from 'vue'
import { listSchedules } from '../api/schedule'
const weekText = {1:'一',2:'二',3:'三',4:'四',5:'五',6:'六',7:'日'}
const query = reactive({ semester:'2025-2026-1', weekday:1, startSection:1, endSection:2 })
const list = ref([])
const load = async () => { list.value = await listSchedules(query) }
onMounted(load)
</script>
