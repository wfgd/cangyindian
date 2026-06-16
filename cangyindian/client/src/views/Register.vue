<template>
  <div class="register">
    <van-nav-bar title="注册" left-arrow @click-left="goBack" />
    
    <van-form @submit="handleRegister">
      <van-cell-group>
        <van-field v-model="form.username" label="账号" placeholder="请输入账号" />
        <van-field v-model="form.password" type="password" label="密码" placeholder="请输入密码" />
        <van-field v-model="form.phone" label="手机号" placeholder="请输入手机号" />
      </van-cell-group>
      <van-button type="primary" block native-type="submit">注册</van-button>
    </van-form>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { NavBar as VanNavBar, Form as VanForm, CellGroup as VanCellGroup, Field as VanField, Button as VanButton } from 'vant'
import api from '../utils/api'

const router = useRouter()
const form = ref({
  username: '',
  password: '',
  phone: ''
})

const goBack = () => {
  router.back()
}

const handleRegister = async () => {
  const response = await api.post('/user/register', form.value)
  if (response.code === 200) {
    alert('注册成功，请登录')
    router.push('/login')
  } else {
    alert(response.message)
  }
}
</script>

<style scoped>
.register {
  padding: 20px;
}
</style>