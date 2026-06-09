<template>
  <div class="page-card">
    <div class="toolbar">
      <el-input v-model="query.roomNo" placeholder="教室编号" clearable style="width:160px" />
      <el-input v-model="query.buildingName" placeholder="教学楼" clearable style="width:160px" />
      <el-select v-model="query.status" placeholder="状态" clearable style="width:130px">
        <el-option label="正常" value="正常"/><el-option label="维修" value="维修"/><el-option label="停用" value="停用"/>
      </el-select>
      <el-button type="primary" @click="load">查询</el-button>
      <el-button type="success" @click="openDialog()">新增教室</el-button>
      <el-button @click="printPage">打印</el-button>
    </div>
    <el-table :data="list" stripe>
      <el-table-column prop="roomNo" label="教室编号" />
      <el-table-column prop="buildingName" label="教学楼" />
      <el-table-column prop="location" label="位置" />
      <el-table-column prop="floor" label="楼层" />
      <el-table-column prop="capacity" label="座位数" />
      <el-table-column prop="orientation" label="朝向" />
      <el-table-column prop="status" label="状态" />
      <el-table-column label="设备" min-width="180">
        <template #default="scope">{{ deviceText(scope.row.device) }}</template>
      </el-table-column>
      <el-table-column label="操作" width="170">
        <template #default="scope">
          <el-button size="small" @click="openDialog(scope.row)">编辑</el-button>
          <el-button size="small" type="danger" @click="remove(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" title="教室信息" width="680px">
      <el-form :model="form" label-width="90px">
        <el-row :gutter="12">
          <el-col :span="12"><el-form-item label="教室编号"><el-input v-model="form.roomNo" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="教学楼"><el-input v-model="form.buildingName" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="位置"><el-input v-model="form.location" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="楼层"><el-input-number v-model="form.floor" :min="1" style="width:100%" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="座位数"><el-input-number v-model="form.capacity" :min="1" style="width:100%" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="朝向"><el-input v-model="form.orientation" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="状态"><el-select v-model="form.status" style="width:100%"><el-option label="正常" value="正常"/><el-option label="维修" value="维修"/><el-option label="停用" value="停用"/></el-select></el-form-item></el-col>
        </el-row>
        <el-divider>设备配置</el-divider>
        <el-checkbox v-model="form.device.hasBlackboard">黑板</el-checkbox>
        <el-checkbox v-model="form.device.hasDeskChair">桌椅</el-checkbox>
        <el-checkbox v-model="form.device.hasMultimedia">多媒体</el-checkbox>
        <el-checkbox v-model="form.device.hasProjector">投影</el-checkbox>
        <el-checkbox v-model="form.device.hasAirConditioner">空调</el-checkbox>
        <el-form-item label="设备说明" style="margin-top:16px"><el-input v-model="form.device.deviceDesc" /></el-form-item>
      </el-form>
      <template #footer><div class="dialog-footer"><el-button @click="dialogVisible=false">取消</el-button><el-button type="primary" @click="submit">保存</el-button></div></template>
    </el-dialog>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessageBox, ElMessage } from 'element-plus'
import { listClassrooms, saveClassroom, updateClassroom, deleteClassroom } from '../api/classroom'

const query = reactive({})
const list = ref([])
const dialogVisible = ref(false)
const form = reactive({ device: {} })
const defaultForm = () => ({ roomNo:'', buildingName:'', location:'', floor:1, capacity:50, orientation:'南', status:'正常', remark:'', device:{ hasBlackboard:true, hasDeskChair:true, hasMultimedia:false, hasProjector:false, hasAirConditioner:false, deviceDesc:'', status:'正常' } })
const load = async () => { list.value = await listClassrooms(query) }
const openDialog = row => { Object.assign(form, defaultForm(), row ? JSON.parse(JSON.stringify(row)) : {}); if(!form.device) form.device = defaultForm().device; dialogVisible.value = true }
const submit = async () => { form.id ? await updateClassroom(form) : await saveClassroom(form); ElMessage.success('保存成功'); dialogVisible.value=false; load() }
const remove = id => ElMessageBox.confirm('确认删除该教室？').then(async()=>{ await deleteClassroom(id); ElMessage.success('删除成功'); load() })
const printPage = () => window.print()
const deviceText = d => !d ? '-' : ['hasBlackboard','hasDeskChair','hasMultimedia','hasProjector','hasAirConditioner'].map((k,i)=>d[k]?['黑板','桌椅','多媒体','投影','空调'][i]:null).filter(Boolean).join('、')
onMounted(load)
</script>
