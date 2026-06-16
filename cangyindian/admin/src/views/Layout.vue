<template>
  <el-container style="height: 100vh">
    <el-aside width="200px" style="background: #2c3e50">
      <div class="logo">餐厅管理系统</div>
      <el-menu :default-active="activeMenu" mode="vertical" background-color="#2c3e50" text-color="#fff" active-text-color="#409eff">
        <el-menu-item index="/admin/dashboard" @click="navigate('/admin/dashboard')">
          <el-icon><component :is="icons.HomeFilled" /></el-icon>
          <span>首页</span>
        </el-menu-item>
        <el-menu-item index="/admin/dish" @click="navigate('/admin/dish')">
          <el-icon><component :is="icons.Food" /></el-icon>
          <span>菜品管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/category" @click="navigate('/admin/category')">
          <el-icon><component :is="icons.List" /></el-icon>
          <span>分类管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/table" @click="navigate('/admin/table')">
          <el-icon><component :is="icons.Grid" /></el-icon>
          <span>桌台管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/order" @click="navigate('/admin/order')">
          <el-icon><component :is="icons.ShoppingCart" /></el-icon>
          <span>订单管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/user" @click="navigate('/admin/user')">
          <el-icon><component :is="icons.User" /></el-icon>
          <span>会员管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/report" @click="navigate('/admin/report')">
          <el-icon><component :is="icons.DataAnalysis" /></el-icon>
          <span>数据报表</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header style="background: #fff; border-bottom: 1px solid #eee; display: flex; justify-content: space-between; align-items: center;">
        <span>欢迎, {{ user?.username }}</span>
        <el-button @click="logout" type="text">退出登录</el-button>
      </el-header>
      <el-main>
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { HomeFilled, Food, List, Grid, ShoppingCart, User, DataAnalysis } from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()

const icons = { HomeFilled, Food, List, Grid, ShoppingCart, User, DataAnalysis }

const user = ref(JSON.parse(localStorage.getItem('user') || '{}'))

const activeMenu = computed(() => {
  return '/' + route.name.toLowerCase()
})

const navigate = (path) => {
  router.push(path)
}

const logout = () => {
  localStorage.removeItem('token')
  localStorage.removeItem('user')
  window.location.href = '/login'
}
</script>

<style scoped>
.logo {
  color: white;
  font-size: 18px;
  padding: 20px;
  text-align: center;
  border-bottom: 1px solid #34495e;
}
</style>