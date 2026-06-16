<template>
  <div>
    <el-row style="margin-bottom: 20px;">
      <el-col :span="6">
        <el-select v-model="statusFilter" placeholder="订单状态">
          <el-option label="全部" :value="-1" />
          <el-option label="待接单" :value="0" />
          <el-option label="制作中" :value="1" />
          <el-option label="已完成" :value="2" />
          <el-option label="已结账" :value="3" />
          <el-option label="已取消" :value="4" />
        </el-select>
      </el-col>
      <el-col :span="6">
        <el-select v-model="typeFilter" placeholder="订单类型">
          <el-option label="全部" :value="-1" />
          <el-option label="到店用餐" :value="1" />
          <el-option label="自取" :value="2" />
          <el-option label="外卖" :value="3" />
        </el-select>
      </el-col>
    </el-row>
    
    <el-table :data="orders" border>
      <el-table-column prop="orderId" label="订单号" />
      <el-table-column prop="tableNo" label="桌台" />
      <el-table-column prop="orderType" label="类型">
        <template #default="scope">
          {{ typeMap[scope.row.orderType] || '未知' }}
        </template>
      </el-table-column>
      <el-table-column prop="totalPrice" label="金额" />
      <el-table-column prop="payStatus" label="支付">
        <template #default="scope">
          <el-tag :type="scope.row.payStatus === 1 ? 'success' : 'warning'">
            {{ scope.row.payStatus === 1 ? '已支付' : '未支付' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="orderStatus" label="状态">
        <template #default="scope">
          <el-tag :type="statusTypeMap[scope.row.orderStatus]">
            {{ statusMap[scope.row.orderStatus] }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="下单时间" />
      <el-table-column label="操作">
        <template #default="scope">
          <el-button @click="viewDetail(scope.row)">详情</el-button>
          <el-button v-if="scope.row.orderStatus === 0" type="success" @click="updateStatus(scope.row.orderId, 1)">接单</el-button>
          <el-button v-if="scope.row.orderStatus === 1" type="primary" @click="updateStatus(scope.row.orderId, 2)">完成</el-button>
          <el-button v-if="scope.row.orderStatus === 2" type="warning" @click="checkout(scope.row)">结账</el-button>
          <el-button v-if="scope.row.orderStatus < 3" type="danger" @click="updateStatus(scope.row.orderId, 4)">取消</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <el-dialog title="订单详情" v-model="showDetailModal" width="600px">
      <div v-if="orderDetail">
        <el-row>
          <el-col :span="12">订单号: {{ orderDetail.orderId }}</el-col>
          <el-col :span="12">下单时间: {{ orderDetail.createTime }}</el-col>
        </el-row>
        <el-row>
          <el-col :span="12">桌台: {{ orderDetail.tableNo || '无' }}</el-col>
          <el-col :span="12">类型: {{ typeMap[orderDetail.orderType] }}</el-col>
        </el-row>
        <el-row>
          <el-col :span="12">金额: ¥{{ orderDetail.totalPrice }}</el-col>
          <el-col :span="12">状态: {{ statusMap[orderDetail.orderStatus] }}</el-col>
        </el-row>
        <el-divider />
        <h4>菜品明细</h4>
        <el-table :data="orderDetail.items" border>
          <el-table-column prop="dishName" label="菜品" />
          <el-table-column prop="dishNum" label="数量" />
          <el-table-column prop="singlePrice" label="单价" />
        </el-table>
      </div>
      <template #footer>
        <el-button @click="showDetailModal = false">关闭</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import api from '../utils/api'

const orders = ref([])
const statusFilter = ref(-1)
const typeFilter = ref(-1)
const showDetailModal = ref(false)
const orderDetail = ref(null)

const statusMap = { 0: '待接单', 1: '制作中', 2: '已完成', 3: '已结账', 4: '已取消' }
const statusTypeMap = { 0: 'warning', 1: 'info', 2: 'success', 3: 'primary', 4: 'danger' }
const typeMap = { 1: '到店用餐', 2: '自取', 3: '外卖' }

const loadOrders = async () => {
  const response = await api.get('/order/list')
  if (response.code === 200) {
    orders.value = response.data
  }
}

const filteredOrders = computed(() => {
  return orders.value.filter(order => {
    if (statusFilter.value !== -1 && order.orderStatus !== statusFilter.value) return false
    if (typeFilter.value !== -1 && order.orderType !== typeFilter.value) return false
    return true
  })
})

const viewDetail = async (order) => {
  const response = await api.get(`/order/${order.orderId}`)
  if (response.code === 200) {
    orderDetail.value = response.data
    showDetailModal.value = true
  }
}

const updateStatus = async (orderId, status) => {
  await api.put(`/order/status?orderId=${orderId}&status=${status}`)
  loadOrders()
}

const checkout = async (order) => {
  await api.put(`/order/pay?orderId=${order.orderId}`)
  await api.put(`/order/status?orderId=${order.orderId}&status=3`)
  loadOrders()
}

onMounted(() => {
  loadOrders()
})
</script>