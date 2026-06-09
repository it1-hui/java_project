<template>
  <div>
    <div class="stat-grid">
      <div class="stat-card"><div class="label">教室总数</div><div class="value">{{ overview.totalClassroom || 0 }}</div></div>
      <div class="stat-card"><div class="label">可用教室</div><div class="value">{{ overview.availableClassroom || 0 }}</div></div>
      <div class="stat-card"><div class="label">总座位数</div><div class="value">{{ overview.totalSeat || 0 }}</div></div>
      <div class="stat-card"><div class="label">课程安排数</div><div class="value">{{ overview.totalCourse || 0 }}</div></div>
    </div>
    <div class="chart-grid">
      <div class="page-card"><div class="table-title">各教学楼教室数量</div><div ref="buildingChart" class="chart-box"></div></div>
      <div class="page-card"><div class="table-title">设备配置统计</div><div ref="deviceChart" class="chart-box"></div></div>
    </div>
    <div class="page-card" style="margin-top:16px;">
      <div class="table-title">教室利用率排行榜</div>
      <el-table :data="utilization" stripe>
        <el-table-column prop="roomNo" label="教室编号" />
        <el-table-column prop="buildingName" label="教学楼" />
        <el-table-column prop="capacity" label="座位数" />
        <el-table-column prop="usedSections" label="已排节次" />
        <el-table-column prop="totalSections" label="可排节次" />
        <el-table-column label="利用率">
          <template #default="scope">
            <el-progress :percentage="scope.row.utilizationRate" :stroke-width="12" />
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref, nextTick } from 'vue'
import * as echarts from 'echarts'
import { getOverview, getBuildingStats, getDeviceStats, getUtilization } from '../api/statistics'

const overview = reactive({})
const utilization = ref([])
const buildingChart = ref(null)
const deviceChart = ref(null)

onMounted(async () => {
  Object.assign(overview, await getOverview())
  const building = await getBuildingStats()
  const device = await getDeviceStats()
  utilization.value = await getUtilization({ semester: '2025-2026-1' })
  await nextTick()
  echarts.init(buildingChart.value).setOption({
    tooltip: {}, grid: { left: 40, right: 20, top: 30, bottom: 40 },
    xAxis: { type: 'category', data: building.map(i => i.buildingName) },
    yAxis: { type: 'value' ,minInterval: 1, interval: 1, axisLabel: {formatter: '{value}'}},
    series: [{ type: 'bar', data: building.map(i => i.classroomCount), barWidth: 36, itemStyle: { borderRadius: [8,8,0,0] } }]
  })
  echarts.init(deviceChart.value).setOption({
    tooltip: { trigger: 'item' }, legend: { bottom: 0 },
    series: [{ type: 'pie', radius: ['42%', '68%'], data: [
      { name: '黑板', value: device.blackboardCount || 0 },
      { name: '多媒体', value: device.multimediaCount || 0 },
      { name: '桌椅', value: device.deskChairCount || 0 },
      { name: '投影', value: device.projectorCount || 0 },
      { name: '空调', value: device.airConditionerCount || 0 }
    ] }]
  })
})
</script>
