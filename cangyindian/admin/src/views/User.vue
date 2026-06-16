<template>
  <div>
    <el-row style="margin-bottom: 20px;">
      <el-col :span="12">
        <el-input v-model="searchKeyword" placeholder="搜索会员" @keyup.enter="loadUsers" />
      </el-col>
      <el-col :span="4">
        <el-select v-model="roleFilter" placeholder="角色">
          <el-option label="全部" :value="-1" />
          <el-option label="顾客" :value="0" />
          <el-option label="管理员" :value="1" />
        </el-select>
      </el-col>
    </el-row>
    
    <el-table :data="users" border>
      <el-table-column prop="userId" label="ID" />
      <el-table-column prop="username" label="账号" />
      <el-table-column prop="phone" label="手机号" />
      <el-table-column prop="role" label="角色">
        <template #default="scope">
          <el-tag :type="scope.row.role === 1 ? 'primary' : 'success'">
            {{ scope.row.role === 1 ? '管理员' : '顾客' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="points" label="积分" />
      <el-table-column label="操作">
        <template #default="scope">
          <el-button @click="addPoints(scope.row)">充值积分</el-button>
          <el-button v-if="scope.row.role === 0" type="danger" @click="deleteUser(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <el-dialog title="充值积分" v-model="showPointsModal">
      <el-form :model="pointsForm">
        <el-form-item label="会员">
          <el-input :value="pointsForm.username" disabled />
        </el-form-item>
        <el-form-item label="当前积分">
          <el-input :value="pointsForm.currentPoints" disabled />
        </el-form-item>
        <el-form-item label="充值积分">
          <el-input v-model="pointsForm.addPoints" type="number" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showPointsModal = false">取消</el-button>
        <el-button type="primary" @click="savePoints">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import api from '../utils/api'

const users = ref([])
const searchKeyword = ref('')
const roleFilter = ref(-1)
const showPointsModal = ref(false)
const pointsForm = ref({
  userId: null,
  username: '',
  currentPoints: 0,
  addPoints: 0
})

const loadUsers = async () => {
  const response = await api.get('/admin/user/list')
  if (response.code === 200) {
    users.value = response.data
  }
}

const filteredUsers = computed(() => {
  return users.value.filter(user => {
    if (searchKeyword.value && !user.username.includes(searchKeyword.value)) return false
    if (roleFilter.value !== -1 && user.role !== roleFilter.value) return false
    return true
  })
})

const addPoints = (user) => {
  pointsForm.value = {
    userId: user.userId,
    username: user.username,
    currentPoints: user.points,
    addPoints: 0
  }
  showPointsModal.value = true
}

const savePoints = async () => {
  await api.put(`/admin/user/points?userId=${pointsForm.value.userId}&points=${pointsForm.value.addPoints}`)
  showPointsModal.value = false
  loadUsers()
}

const deleteUser = async (user) => {
  if (confirm(`确定删除会员 "${user.username}" 吗？`)) {
    await api.delete(`/admin/user/${user.userId}`)
    loadUsers()
  }
}

onMounted(() => {
  loadUsers()
})
</script>