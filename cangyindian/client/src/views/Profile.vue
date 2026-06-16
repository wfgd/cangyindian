<template>
  <div class="profile">
    <div class="profile-header">
      <div class="avatar">
        <van-icon name="user" size="48" />
      </div>
      <div class="user-info" v-if="user">
        <div class="username">{{ user.username }}</div>
        <div class="points">积分: {{ user.points }}</div>
      </div>
      <div v-else class="not-login">
        <van-button type="primary" @click="navigate('/login')">登录</van-button>
      </div>
    </div>
    
    <van-cell-group v-if="user" class="menu-group">
      <van-cell title="我的订单" icon="file-text" @click="navigate('/order')" />
      <van-cell title="预约订座" icon="calendar" @click="navigate('/reserve')" />
      <van-cell title="门店信息" icon="map-marker" @click="navigate('/store')" />
      <van-cell title="修改密码" icon="lock" />
      <van-cell title="关于我们" icon="info-o" />
    </van-cell-group>
    
    <van-cell-group v-if="user" class="menu-group">
      <van-cell title="退出登录" icon="log-out" @click="logout" />
    </van-cell-group>
    
    <TabBar />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { CellGroup as VanCellGroup, Cell as VanCell, Icon as VanIcon, Button as VanButton } from 'vant'
import TabBar from '../components/TabBar.vue'

const router = useRouter()
const user = ref(null)

const navigate = (path) => {
  router.push(path)
}

const logout = () => {
  if (confirm('确定退出登录吗？')) {
    localStorage.removeItem('token')
    localStorage.removeItem('user')
    user.value = null
    router.push('/')
  }
}

const loadUser = () => {
  const stored = localStorage.getItem('user')
  if (stored) {
    user.value = JSON.parse(stored)
  }
}

onMounted(() => {
  loadUser()
})
</script>

<style scoped>
.profile-header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 30px 20px;
  display: flex;
  align-items: center;
  gap: 15px;
}

.avatar {
  width: 80px;
  height: 80px;
  background: rgba(255,255,255,0.2);
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  color: white;
}

.user-info {
  color: white;
}

.username {
  font-size: 20px;
  font-weight: bold;
}

.points {
  font-size: 14px;
  opacity: 0.8;
}

.not-login {
  flex: 1;
  text-align: right;
}

.menu-group {
  margin: 15px;
  background: white;
  border-radius: 10px;
}
</style>