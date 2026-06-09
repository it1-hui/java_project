<template>
  <div class="page-card">
    <el-form :model="form" label-width="100px">
      <el-row :gutter="12">
        <el-col :span="6"><el-form-item label="学期"><el-input v-model="form.semester" /></el-form-item></el-col>
        <el-col :span="6"><el-form-item label="星期"><el-select v-model="form.weekday" style="width:100%"><el-option v-for="i in 7" :key="i" :label="`周${weekText[i]}`" :value="i" /></el-select></el-form-item></el-col>
        <el-col :span="6"><el-form-item label="开始节次"><el-input-number v-model="form.startSection" :min="1" :max="12" style="width:100%" /></el-form-item></el-col>
        <el-col :span="6"><el-form-item label="结束节次"><el-input-number v-model="form.endSection" :min="1" :max="12" style="width:100%" /></el-form-item></el-col>
        <el-col :span="6"><el-form-item label="上课人数"><el-input-number v-model="form.studentCount" :min="1" style="width:100%" /></el-form-item></el-col>
        <el-col :span="6"><el-form-item label="期望教学楼"><el-input v-model="form.buildingName" placeholder="可不填" /></el-form-item></el-col>
        <el-col :span="12"><el-form-item label="设备要求"><el-checkbox v-model="form.needBlackboard">黑板</el-checkbox><el-checkbox v-model="form.needMultimedia">多媒体</el-checkbox><el-checkbox v-model="form.needProjector">投影</el-checkbox><el-checkbox v-model="form.needAirConditioner">空调</el-checkbox></el-form-item></el-col>
      </el-row>
      <el-button type="primary" size="large" @click="submit">生成排课建议</el-button>
    </el-form>
    <el-divider />
    <el-table :data="list" stripe>
      <el-table-column type="index" label="排名" width="70" />
      <el-table-column prop="roomNo" label="教室" />
      <el-table-column prop="buildingName" label="教学楼" />
      <el-table-column prop="floor" label="楼层" />
      <el-table-column prop="capacity" label="座位数" />
      <el-table-column prop="deviceText" label="设备" />
      <el-table-column label="推荐分" width="180"><template #default="s"><el-progress :percentage="s.row.score" /></template></el-table-column>
      <el-table-column prop="reason" label="推荐原因" min-width="260" />
    </el-table>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { suggestSchedule } from '../api/schedule'
const weekText = {1:'一',2:'二',3:'三',4:'四',5:'五',6:'六',7:'日'}
const form = reactive({ semester:'2025-2026-1', weekday:1, startSection:3, endSection:4, studentCount:80, buildingName:'综合楼', needBlackboard:true, needMultimedia:true, needProjector:false, needAirConditioner:false })
const list = ref([])
const submit = async () => { list.value = await suggestSchedule(form) }
</script>
