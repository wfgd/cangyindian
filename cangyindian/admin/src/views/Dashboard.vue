<template>
  <div class="dashboard">
    <el-row :gutter="20">
      <el-col :span="6">
        <div class="stat-card">
          <div class="stat-icon bg-blue">
            <el-icon><component :is="icons.ShoppingCart" /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ todayOrders }}</div>
            <div class="stat-label">今日订单</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card">
          <div class="stat-icon bg-green">
            <el-icon><component :is="icons.Money" /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">¥{{ todayRevenue }}</div>
            <div class="stat-label">今日营业额</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card">
          <div class="stat-icon bg-orange">
            <el-icon><component :is="icons.Food" /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ totalDishes }}</div>
            <div class="stat-label">菜品总数</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card">
          <div class="stat-icon bg-purple">
            <el-icon><component :is="icons.Grid" /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ availableTables }}</div>
            <div class="stat-label">空闲桌台</div>
          </div>
        </div>
      </el-col>
    </el-row>
    <el-row style="margin-top: 20px;">
      <el-col :span="12">
        <el-card title="订单状态统计">
          <el-table :data="orderStats" border>
            <el-table-column prop="status" label="状态" />
            <el-table-column prop="count" label="数量" />
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card title="热销菜品">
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
import { ShoppingCart, Money, Food, Grid } from '@element-plus/icons-vue'
import api from '../utils/api'

const icons = { ShoppingCart, Money, Food, Grid }

const todayOrders = ref(0)
const todayRevenue = ref(0)
const totalDishes = ref(0)
const availableTables = ref(0)
const orderStats = ref([])
const hotDishes = ref([])

const loadData = async () => {
  const today = new Date().toISOString().split('T')[0]
  const report = await api.get(`/admin/report/daily?date=${today}`)
  if (report.code === 200) {
    todayOrders.value = report.data.orderCount
    todayRevenue.value = report.data.totalRevenue
  }
  
  const dishes = await api.get('/dish/list')
  if (dishes.code === 200) {
    totalDishes.value = dishes.data.length
  }
  
  const tables = await api.get('/table/list')
  if (tables.code === 200) {
    availableTables.value = tables.data.filter(t => t.status === 0).length
  }
  
  const orders = await api.get('/order/list')
  if (orders.code === 200) {
    const stats = {}
    const statusMap = { 0: '待接单', 1: '制作中', 2: '已完成', 3: '已结账', 4: '已取消' }
    orders.data.forEach(order => {
      const status = statusMap[order.orderStatus] || '未知'
      stats[status] = (stats[status] || 0) + 1
    })
    orderStats.value = Object.entries(stats).map(([status, count]) => ({ status, count }))
  }
  
  const hot = await api.get('/admin/report/hot')
  if (hot.code === 200) {
    const dishCount = hot.data.dishCount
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
  loadData()
})
</script>

<style scoped>
.stat-card {
  display: flex;
  align-items: center;
  padding: 20px;
  background: white;
  border-radius: 10px;
  box-shadow: 0 0 10px rgba(0, 0, 0, 0.05);
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  color: white;
  font-size: 24px;
  margin-right: 20px;
}

.bg-blue { background: #409eff; }
.bg-green { background: #67c23a; }
.bg-orange { background: #e6a23c; }
.bg-purple { background: #909399; }

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #333;
}

.stat-label {
  color: #999;
  font-size: 14px;
}
</style>