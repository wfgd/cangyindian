<template>
  <div class="menu">
    <van-search v-model="searchKeyword" placeholder="搜索菜品" @search="loadDishes" />
    
    <div class="menu-content">
      <div class="category-list">
        <div 
          v-for="cat in categories" 
          :key="cat.categoryId"
          :class="['category-item', selectedCategory === cat.categoryId ? 'active' : '']"
          @click="selectCategory(cat.categoryId)"
        >
          {{ cat.categoryName }}
        </div>
      </div>
      
      <div class="dish-content">
        <div v-for="dish in filteredDishes" :key="dish.dishId" class="dish-card">
          <img :src="dish.image" :alt="dish.dishName" />
          <div class="dish-body">
            <div class="dish-header">
              <span class="dish-name">{{ dish.dishName }}</span>
              <span class="dish-price">¥{{ dish.price }}</span>
            </div>
            <p class="dish-remark">{{ dish.remark }}</p>
            <div class="dish-footer">
              <span class="stock">库存: {{ dish.stock }}</span>
              <div class="add-btn" v-if="dish.status === 1 && dish.stock > 0" @click="addToCart(dish)">
                <van-icon name="plus" />
              </div>
              <span v-else class="sold-out">售罄</span>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <div v-if="cartStore.items.length > 0" class="cart-bar">
      <div class="cart-info">
        <van-icon name="shopping-cart" />
        <span class="cart-count">{{ cartStore.getItemCount() }}</span>
        <span class="cart-total">¥{{ cartStore.getTotal().toFixed(2) }}</span>
      </div>
      <van-button type="danger" @click="navigate('/cart')">去结算</van-button>
    </div>
    
    <TabBar />
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { Search as VanSearch, Icon as VanIcon, Button as VanButton } from 'vant'
import TabBar from '../components/TabBar.vue'
import api from '../utils/api'
import { cartStore } from '../utils/store'

const router = useRouter()
const categories = ref([])
const dishes = ref([])
const selectedCategory = ref(null)
const searchKeyword = ref('')

const selectCategory = (categoryId) => {
  selectedCategory.value = selectedCategory.value === categoryId ? null : categoryId
}

const filteredDishes = computed(() => {
  let result = dishes.value
  if (selectedCategory.value) {
    result = result.filter(d => d.categoryId === selectedCategory.value)
  }
  if (searchKeyword.value) {
    result = result.filter(d => d.dishName.includes(searchKeyword.value))
  }
  return result
})

const addToCart = (dish) => {
  cartStore.addItem(dish)
}

const navigate = (path) => {
  router.push(path)
}

const loadCategories = async () => {
  const response = await api.get('/category/list')
  if (response.code === 200) {
    categories.value = response.data
  }
}

const loadDishes = async () => {
  const response = await api.get('/dish/list')
  if (response.code === 200) {
    dishes.value = response.data
  }
}

onMounted(() => {
  loadCategories()
  loadDishes()
})
</script>

<style scoped>
.menu-content {
  display: flex;
  height: calc(100vh - 130px);
}

.category-list {
  width: 100px;
  background: #f5f5f5;
  overflow-y: auto;
}

.category-item {
  padding: 15px 10px;
  text-align: center;
  font-size: 14px;
  border-left: 3px solid transparent;
}

.category-item.active {
  background: white;
  border-left-color: #ff4d4f;
  color: #ff4d4f;
}

.dish-content {
  flex: 1;
  padding: 10px;
  overflow-y: auto;
}

.dish-card {
  display: flex;
  gap: 10px;
  padding: 10px;
  background: white;
  border-radius: 10px;
  margin-bottom: 10px;
}

.dish-card img {
  width: 100px;
  height: 100px;
  object-fit: cover;
  border-radius: 8px;
}

.dish-body {
  flex: 1;
  display: flex;
  flex-direction: column;
}

.dish-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.dish-name {
  font-size: 16px;
  font-weight: bold;
}

.dish-price {
  font-size: 18px;
  color: #ff4d4f;
}

.dish-remark {
  font-size: 12px;
  color: #999;
  margin: 5px 0;
}

.dish-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: auto;
}

.stock {
  font-size: 12px;
  color: #999;
}

.add-btn {
  width: 32px;
  height: 32px;
  background: #ff4d4f;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  color: white;
}

.sold-out {
  font-size: 12px;
  color: #ccc;
}

.cart-bar {
  position: fixed;
  bottom: 50px;
  left: 0;
  right: 0;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 15px;
  background: white;
  box-shadow: 0 -2px 10px rgba(0,0,0,0.1);
}

.cart-info {
  display: flex;
  align-items: center;
  gap: 5px;
}

.cart-count {
  background: #ff4d4f;
  color: white;
  font-size: 12px;
  width: 20px;
  height: 20px;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
}

.cart-total {
  font-size: 18px;
  font-weight: bold;
  color: #ff4d4f;
  margin-left: 10px;
}
</style>