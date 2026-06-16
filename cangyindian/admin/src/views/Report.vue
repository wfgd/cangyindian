<template>
  <div>
    <el-row :gutter="20">
      <el-col :span="12">
        <el-card title="今日统计">
          <el-form :model="dateForm" inline>
            <el-form-item label="日期">
              <el-date-picker v-model="dateForm.date" type="date" />
            </el-form-item>
            <el-form-item>
              <el-button @click="loadDailyReport">查询</el-button>
            </el-form-item>
          </el-form>
          <div class="report-stats">
            <div class="stat-item">
              <div class="stat-value">¥{{ dailyReport.totalRevenue }}</div>
              <div class="stat-label">营业额</div>
            </div>
            <div class="stat-item">
              <div class="stat-value">{{ dailyReport.orderCount }}</div>
              <div class="stat-label">订单数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card title="本周统计">
          <el-form :model="weekForm" inline>
            <el-form-item label="开始日期">
              <el-date-picker v-model="weekForm.startDate" type="date" />
            </el-form-item>
            <el-form-item label="结束日期">
              <el-date-picker v-model="weekForm.endDate" type="date" />
            </el-form-item>
            <el-form-item>
              <el-button @click="loadWeeklyReport">查询</el-button>
            </el-form-item>
          </el-form>
          <div class="report-stats">
            <div class="stat-item">
              <div class="stat-value">¥{{ weeklyReport.totalRevenue }}</div>
              <div class="stat-label">营业额</div>
            </div>
            <div class="stat-item">
              <div class="stat-value">{{ weeklyReport.orderCount }}</div>
              <div class="stat-label">订单数</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    
    <el-row style="margin-top: 20px;">
      <el-col :span="24">
        <el-card title="热销菜品TOP5">
          <el-table :data="hotDishes" border>
            <el-table-column prop="rank" label="排名" />
            <el-table-column prop="name" label="菜品" />
            <el-table-column prop="count" label="销量" />
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import api from '../utils/api'

const dateForm = ref({
  date: new Date().toISOString().split('T')[0]
})

const weekForm = ref({
  startDate: '',
  endDate: new Date().toISOString().split('T')[0]
})

const dailyReport = ref({
  totalRevenue: 0,
  orderCount: 0
})

const weeklyReport = ref({
  totalRevenue: 0,
  orderCount: 0
})

const hotDishes = ref([])

const loadDailyReport = async () => {
  const response = await api.get(`/admin/report/daily?date=${dateForm.value.date}`)
  if (response.code === 200) {
    dailyReport.value = response.data
  }
}

const loadWeeklyReport = async () => {
  if (!weekForm.value.startDate || !weekForm.value.endDate) {
    alert('请选择日期范围')
    return
  }
  const response = await api.get(`/admin/report/weekly?startDate=${weekForm.value.startDate}&endDate=${weekForm.value.endDate}`)
  if (response.code === 200) {
    weeklyReport.value = response.data
  }
}

const loadHotDishes = async () => {
  const response = await api.get('/admin/report/hot')
  if (response.code === 200) {
    const dishCount = response.data.dishCount
    const sorted = Object.entries(dishCount)
      .sort((a, b) => b[1] - a[1])
      .slice(0, 5)
    hotDishes.value = sorted.map(([id, count], index) => ({
      rank: index + 1,
      name: `菜品${id}`,
      count
    }))
  }
}

onMounted(() => {
  loadDailyReport()
  loadHotDishes()
  
  const today = new Date()
  const monday = new Date(today)
  monday.setDate(today.getDate() - today.getDay() + 1)
  weekForm.value.startDate = monday.toISOString().split('T')[0]
})
</script>

<style scoped>
.report-stats {
  display: flex;
  gap: 40px;
  margin-top: 20px;
}

.stat-item {
  flex: 1;
  text-align: center;
}

.stat-value {
  font-size: 32px;
  font-weight: bold;
  color: #333;
}

.stat-label {
  color: #999;
  font-size: 14px;
}
</style>