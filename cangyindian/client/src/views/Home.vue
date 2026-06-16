<template>
  <div class="home">
    <div class="banner">
      <img src="https://neeko-copilot.bytedance.net/api/text_to_image?prompt=Chinese%20restaurant%20interior%20delicious%20food&image_size=landscape_16_9" alt="餐厅banner" />
      <div class="banner-overlay">
        <h1>欢迎光临餐厅</h1>
        <p>美味佳肴，尽在掌握</p>
      </div>
    </div>
    
    <div class="quick-actions">
      <div class="action-item" @click="navigate('/menu')">
        <div class="action-icon">🍽️</div>
        <span>在线点餐</span>
      </div>
      <div class="action-item" @click="navigate('/reserve')">
        <div class="action-icon">📅</div>
        <span>预约订座</span>
      </div>
      <div class="action-item" @click="navigate('/store')">
        <div class="action-icon">📍</div>
        <span>门店信息</span>
      </div>
    </div>
    
    <van-card title="热销菜品" class="hot-dishes">
      <div class="dish-list">
        <div v-for="dish in hotDishes" :key="dish.dishId" class="dish-item" @click="navigate('/menu')">
          <img :src="dish.image" :alt="dish.dishName" />
          <div class="dish-info">
            <div class="dish-name">{{ dish.dishName }}</div>
            <div class="dish-price">¥{{ dish.price }}</div>
          </div>
        </div>
      </div>
    </van-card>
    
    <van-card title="今日特惠" class="special">
      <div class="special-content">
        <img src="https://neeko-copilot.bytedance.net/api/text_to_image?prompt=discount%20promotion%20food&image_size=square" alt="特惠" />
        <div class="special-info">
          <h3>满100减20</h3>
          <p>活动时间：全天有效</p>
          <van-button type="primary" size="small" @click="navigate('/menu')">立即点餐</van-button>
        </div>
      </div>
    </van-card>
    
    <TabBar />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import TabBar from '../components/TabBar.vue'
import api from '../utils/api'

const router = useRouter()
const hotDishes = ref([])

const navigate = (path) => {
  router.push(path)
}

const loadHotDishes = async () => {
  const response = await api.get('/dish/list')
  if (response.code === 200) {
    hotDishes.value = response.data.slice(0, 4)
  }
}

onMounted(() => {
  loadHotDishes()
})
</script>

<style scoped>
.banner {
  position: relative;
  height: 200px;
}

.banner img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.banner-overlay {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  padding: 20px;
  background: linear-gradient(transparent, rgba(0,0,0,0.6));
  color: white;
}

.banner-overlay h1 {
  margin: 0;
  font-size: 24px;
}

.banner-overlay p {
  margin: 5px 0 0;
  font-size: 14px;
  opacity: 0.8;
}

.quick-actions {
  display: flex;
  padding: 15px;
  gap: 15px;
}

.action-item {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 15px;
  background: white;
  border-radius: 10px;
  box-shadow: 0 0 10px rgba(0,0,0,0.05);
}

.action-icon {
  font-size: 32px;
  margin-bottom: 5px;
}

.action-item span {
  font-size: 12px;
}

.hot-dishes {
  margin: 15px;
}

.dish-list {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 10px;
}

.dish-item {
  display: flex;
  gap: 10px;
  padding: 10px;
  background: #f9f9f9;
  border-radius: 8px;
}

.dish-item img {
  width: 80px;
  height: 80px;
  object-fit: cover;
  border-radius: 8px;
}

.dish-info {
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.dish-name {
  font-size: 14px;
  font-weight: bold;
}

.dish-price {
  font-size: 16px;
  color: #ff4d4f;
  margin-top: 5px;
}

.special {
  margin: 15px;
}

.special-content {
  display: flex;
  gap: 15px;
}

.special-content img {
  width: 100px;
  height: 100px;
  object-fit: cover;
  border-radius: 8px;
}

.special-info {
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.special-info h3 {
  margin: 0;
  color: #ff4d4f;
}

.special-info p {
  margin: 5px 0 10px;
  font-size: 12px;
  color: #999;
}
</style>