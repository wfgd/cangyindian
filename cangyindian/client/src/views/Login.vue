<template>
  <div class="login">
    <div class="login-header">
      <van-icon name="shop-o" size="64" />
      <h1>餐厅点餐系统</h1>
    </div>
    
    <van-form @submit="handleLogin">
      <van-cell-group>
        <van-field v-model="form.username" label="账号" placeholder="请输入账号" />
        <van-field v-model="form.password" type="password" label="密码" placeholder="请输入密码" />
      </van-cell-group>
      <van-button type="primary" block native-type="submit">登录</van-button>
    </van-form>
    
    <div class="links">
      <span @click="navigate('/register')">注册账号</span>
    </div>
    
    <div class="tips">
      <p>测试账号: user1 / user123</p>
      <p>管理员账号: admin / admin123</p>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import api from '../utils/api'

const router = useRouter()
const form = ref({
  username: '',
  password: ''
})

const navigate = (path) => {
  router.push(path)
}

const handleLogin = async () => {
  const response = await api.post('/user/login', form.value)
  if (response.code === 200) {
    localStorage.setItem('token', response.data.token)
    localStorage.setItem('user', JSON.stringify(response.data.user))
    alert('登录成功')
    router.push('/')
  } else {
    alert(response.message)
  }
}
</script>

<style scoped>
.login {
  padding: 30px 20px;
}

.login-header {
  text-align: center;
  margin-bottom: 30px;
}

.login-header h1 {
  margin: 20px 0 0;
  color: #333;
}

.links {
  text-align: center;
  margin-top: 20px;
}

.links span {
  color: #409eff;
}

.tips {
  margin-top: 40px;
  text-align: center;
  color: #999;
  font-size: 12px;
}

.tips p {
  margin: 5px 0;
}
</style>