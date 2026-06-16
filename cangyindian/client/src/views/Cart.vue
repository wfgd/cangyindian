<template>
  <div class="cart">
    <van-nav-bar title="购物车" left-arrow @click-left="goBack" />
    
    <div v-if="cartStore.items.length === 0" class="empty-cart">
      <van-icon name="shopping-cart" size="64" color="#ccc" />
      <p>购物车为空</p>
      <van-button type="primary" @click="navigate('/menu')">去点餐</van-button>
    </div>
    
    <div v-else class="cart-items">
      <div v-for="item in cartStore.items" :key="item.dishId" class="cart-item">
        <img :src="item.image" :alt="item.dishName" />
        <div class="item-info">
          <div class="item-name">{{ item.dishName }}</div>
          <div class="item-price">¥{{ item.price }}</div>
        </div>
        <van-stepper 
          v-model="item.quantity" 
          @change="updateQuantity(item.dishId, $event)"
          min="0" 
        />
      </div>
    </div>
    
    <div v-if="cartStore.items.length > 0" class="order-section">
      <van-cell-group>
        <van-cell title="订单类型">
          <template #right-icon>
            <van-radio-group v-model="orderType" direction="horizontal">
              <van-radio name="1">到店用餐</van-radio>
              <van-radio name="2">自取</van-radio>
              <van-radio name="3">外卖</van-radio>
            </van-radio-group>
          </template>
        </van-cell>
        <van-cell v-if="orderType === '1'" title="选择桌台">
          <template #right-icon>
            <van-picker :columns="tables" @confirm="selectTable" />
          </template>
        </van-cell>
        <van-cell title="订单备注">
          <template #right-icon>
            <van-field v-model="remark" placeholder="请输入备注" />
          </template>
        </van-cell>
      </van-cell-group>
      
      <div class="order-summary">
        <div class="summary-row">
          <span>合计</span>
          <span class="total-price">¥{{ cartStore.getTotal().toFixed(2) }}</span>
        </div>
      </div>
      
      <van-button type="danger" block @click="submitOrder">提交订单</van-button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { NavBar as VanNavBar, Icon as VanIcon, Button as VanButton, Stepper as VanStepper, RadioGroup as VanRadioGroup, Radio as VanRadio, CellGroup as VanCellGroup, Cell as VanCell, Picker as VanPicker, Field as VanField } from 'vant'
import api from '../utils/api'
import { cartStore } from '../utils/store'

const router = useRouter()
const orderType = ref('1')
const selectedTable = ref(null)
const remark = ref('')
const tables = ref([])

const goBack = () => {
  router.back()
}

const navigate = (path) => {
  router.push(path)
}

const updateQuantity = (dishId, quantity) => {
  cartStore.updateQuantity(dishId, quantity)
}

const selectTable = (value) => {
  selectedTable.value = value
}

const loadTables = async () => {
  const response = await api.get('/table/list')
  if (response.code === 200) {
    tables.value = response.data.filter(t => t.status === 0).map(t => t.tableNo)
  }
}

const submitOrder = async () => {
  const user = JSON.parse(localStorage.getItem('user') || '{}')
  if (!user.userId) {
    alert('请先登录')
    router.push('/login')
    return
  }
  
  const items = cartStore.items.map(item => ({
    dishId: item.dishId,
    dishNum: item.quantity
  }))
  
  const orderDTO = {
    userId: user.userId,
    tableId: orderType.value === '1' ? selectedTable.value : null,
    orderType: parseInt(orderType.value),
    items,
    remark: remark.value
  }
  
  const response = await api.post('/order', orderDTO)
  if (response.code === 200) {
    alert('下单成功')
    cartStore.clear()
    router.push('/order')
  } else {
    alert(response.message)
  }
}

onMounted(() => {
  loadTables()
})
</script>

<style scoped>
.empty-cart {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 60px 20px;
}

.empty-cart p {
  margin: 20px 0;
  color: #999;
}

.cart-items {
  padding: 15px;
}

.cart-item {
  display: flex;
  align-items: center;
  gap: 15px;
  padding: 15px;
  background: white;
  border-radius: 10px;
  margin-bottom: 10px;
}

.cart-item img {
  width: 80px;
  height: 80px;
  object-fit: cover;
  border-radius: 8px;
}

.item-info {
  flex: 1;
}

.item-name {
  font-size: 16px;
  font-weight: bold;
}

.item-price {
  font-size: 16px;
  color: #ff4d4f;
  margin-top: 5px;
}

.order-section {
  padding: 15px;
}

.order-summary {
  padding: 15px;
  background: white;
  border-radius: 10px;
  margin-bottom: 15px;
}

.summary-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.total-price {
  font-size: 24px;
  font-weight: bold;
  color: #ff4d4f;
}
</style>