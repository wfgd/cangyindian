<template>
  <div class="login-container">
    <div class="login-box">
      <h2>餐厅管理后台</h2>
      <form @submit.prevent="handleLogin">
        <div class="form-item">
          <label>账号</label>
          <input 
            type="text" 
            v-model="loginForm.username" 
            placeholder="请输入账号"
            class="login-input"
          />
        </div>
        <div class="form-item">
          <label>密码</label>
          <input 
            type="password" 
            v-model="loginForm.password" 
            placeholder="请输入密码"
            class="login-input"
          />
        </div>
        <div class="form-item">
          <button type="submit" class="login-button" :disabled="loading">{{ loading ? '登录中...' : '登录' }}</button>
        </div>
      </form>
      <div class="tips">
        <p>管理员账号: admin / admin123</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import api from '../utils/api'

const router = useRouter()

const loginForm = ref({
  username: '',
  password: ''
})

const loading = ref(false)

const handleLogin = async () => {
  // 表单空值验证
  if (!loginForm.value.username.trim()) {
    alert('请输入账号')
    return
  }
  if (!loginForm.value.password.trim()) {
    alert('请输入密码')
    return
  }

  loading.value = true
  try {
    const response = await api.post('/user/login', loginForm.value)
    if (response.code === 200) {
      if (response.data.user.role === 1) {
        localStorage.setItem('token', response.data.token)
        localStorage.setItem('user', JSON.stringify(response.data.user))
        router.push('/admin/dashboard')
      } else {
        alert('请使用管理员账号登录')
      }
    } else {
      alert(response.message)
    }
  } catch (error) {
    console.error('登录失败:', error)
    if (error.response) {
      alert('登录失败: ' + (error.response.data?.message || '服务器错误'))
    } else if (error.request) {
      alert('登录失败: 无法连接到服务器，请检查网络')
    } else {
      alert('登录失败，请检查网络连接或账号密码')
    }
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.login-box {
  width: 400px;
  padding: 40px;
  background: white;
  border-radius: 10px;
  box-shadow: 0 0 20px rgba(0, 0, 0, 0.1);
}

.login-box h2 {
  text-align: center;
  margin-bottom: 30px;
  color: #333;
}

.form-item {
  margin-bottom: 20px;
}

.form-item label {
  display: block;
  margin-bottom: 8px;
  color: #666;
  font-size: 14px;
}

.login-input {
  width: 100%;
  height: 40px;
  padding: 0 15px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  font-size: 14px;
  transition: border-color 0.2s;
  pointer-events: auto;
  cursor: text;
}

.login-input:focus {
  outline: none;
  border-color: #409eff;
}

.login-input::placeholder {
  color: #ccc;
}

.login-button {
  width: 100%;
  height: 40px;
  background: #409eff;
  border: none;
  border-radius: 4px;
  color: white;
  font-size: 14px;
  cursor: pointer;
  transition: background 0.2s;
}

.login-button:hover {
  background: #66b1ff;
}

.login-button:disabled {
  background: #a0cfff;
  cursor: not-allowed;
}

.tips {
  margin-top: 20px;
  text-align: center;
  color: #999;
  font-size: 12px;
}
</style>
