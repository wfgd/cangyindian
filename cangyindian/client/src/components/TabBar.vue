<template>
  <van-tabbar v-model="active" @change="onChange">
    <van-tabbar-item icon="home-o" name="home" @click="navigate('/')">首页</van-tabbar-item>
    <van-tabbar-item icon="shopping-cart" name="menu" @click="navigate('/menu')">点餐</van-tabbar-item>
    <van-tabbar-item icon="file-text" name="order" @click="navigate('/order')">订单</van-tabbar-item>
    <van-tabbar-item icon="user-o" name="profile" @click="navigate('/profile')">我的</van-tabbar-item>
  </van-tabbar>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { Tabbar as VanTabbar, TabbarItem as VanTabbarItem } from 'vant'

const router = useRouter()
const route = useRoute()
const active = ref('home')

const navigate = (path) => {
  router.push(path)
}

const onChange = (name) => {
  const paths = {
    home: '/',
    menu: '/menu',
    order: '/order',
    profile: '/profile'
  }
  router.push(paths[name])
}

onMounted(() => {
  const names = {
    '/': 'home',
    '/menu': 'menu',
    '/order': 'order',
    '/profile': 'profile'
  }
  active.value = names[route.path] || 'home'
})
</script>