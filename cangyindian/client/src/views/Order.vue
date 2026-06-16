<template>
  <div class="order">
    <van-nav-bar title="我的订单" left-arrow @click-left="goBack" />
    
    <van-tabs v-model="activeTab" @change="loadOrders">
      <van-tab title="全部" name="all" />
      <van-tab title="待接单" name="0" />
      <van-tab title="制作中" name="1" />
      <van-tab title="已完成" name="2" />
      <van-tab title="已结账" name="3" />
    </van-tabs>
    
    <div v-if="orders.length === 0" class="empty">
      <van-icon name="file-text" size="64" color="#ccc" />
      <p>暂无订单</p>
    </div>
    
    <van-list v-else v-model="loading" :finished="finished" finished-text="没有更多了">
      <van-card v-for="order in orders" :key="order.orderId" class="order-card">
        <template #title>
          <div class="order-header">
            <span>订单号: {{ order.orderId }}</span>
            <van-tag :type="statusTypeMap[order.orderStatus]">{{ statusMap[order.orderStatus] }}</van-tag>
          </div>
        </template>
        <template #desc>
          <div class="order-items">
            <span v-for="item in getOrderItems(order.orderId)" :key="item.itemId" class="item-tag">
              {{ item.dishName }} x{{ item.dishNum }}
            </span>
          </div>
        </template>
        <template #footer>
          <div class="order-footer">
            <span class="order-time">{{ order.createTime }}</span>
            <span class="order-total">¥{{ order.totalPrice }}</span>
          </div>
        </template>
        <div class="order-actions">
          <van-button v-if="order.orderStatus < 3" type="primary" size="small" @click="cancelOrder(order.orderId)">取消订单</van-button>
          <van-button v-if="order.payStatus === 0" type="danger" size="small" @click="payOrder(order.orderId)">去支付</van-button>
        </div>
      </van-card>
    </van-list>
    
    <TabBar />
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { useRouter } from 'vue-router'
import { NavBar as VanNavBar, Tabs as VanTabs, Tab as VanTab, Icon as VanIcon, List as VanList, Card as VanCard, Tag as VanTag, Button as VanButton } from 'vant'
import TabBar from '../components/TabBar.vue'
import api from '../utils/api'

const router = useRouter()
const activeTab = ref('all')
const orders = ref([])
const loading = ref(false)
const finished = ref(false)
const orderDetails = ref({})

const statusMap = { 0: '待接单', 1: '制作中', 2: '已完成', 3: '已结账', 4: '已取消' }
const statusTypeMap = { 0: 'warning', 1: 'info', 2: 'success', 3: 'primary', 4: 'danger' }

const goBack = () => {
  router.back()
}

const loadOrders = async () => {
  const user = JSON.parse(localStorage.getItem('user') || '{}')
  if (!user.userId) {
    return
  }
  
  const response = await api.get(`/order/list?userId=${user.userId}`)
  if (response.code === 200) {
    orders.value = response.data
    if (activeTab.value !== 'all') {
      orders.value = orders.value.filter(o => o.orderStatus === parseInt(activeTab.value))
    }
    await loadOrderDetails()
  }
}

const loadOrderDetails = async () => {
  for (const order of orders.value) {
    const detail = await api.get(`/order/${order.orderId}`)
    if (detail.code === 200) {
      orderDetails.value[order.orderId] = detail.data.items
    }
  }
}

const getOrderItems = (orderId) => {
  return orderDetails.value[orderId] || []
}

const cancelOrder = async (orderId) => {
  if (confirm('确定取消订单吗？')) {
    await api.put(`/order/status?orderId=${orderId}&status=4`)
    loadOrders()
  }
}

const payOrder = async (orderId) => {
  if (confirm('确认支付吗？')) {
    const response = await api.put(`/order/pay?orderId=${orderId}`)
    if (response.code === 200) {
      alert('支付成功')
      loadOrders()
    }
  }
}

onMounted(() => {
  loadOrders()
})
</script>

<style scoped>
.empty {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 60px 20px;
}

.empty p {
  margin: 20px 0;
  color: #999;
}

.order-card {
  margin: 15px;
}

.order-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.order-items {
  display: flex;
  flex-wrap: wrap;
  gap: 5px;
}

.item-tag {
  background: #f5f5f5;
  padding: 2px 8px;
  border-radius: 4px;
  font-size: 12px;
}

.order-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.order-time {
  font-size: 12px;
  color: #999;
}

.order-total {
  font-size: 16px;
  font-weight: bold;
  color: #ff4d4f;
}

.order-actions {
  display: flex;
  gap: 10px;
  justify-content: flex-end;
  margin-top: 10px;
}
</style>