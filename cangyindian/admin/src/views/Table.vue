<template>
  <div>
    <el-row style="margin-bottom: 20px;">
      <el-col :span="12">
        <el-input v-model="searchKeyword" placeholder="搜索桌台" @keyup.enter="loadTables" />
      </el-col>
      <el-col :span="12" style="text-align: right;">
        <el-button type="primary" @click="showAddModal = true">添加桌台</el-button>
      </el-col>
    </el-row>
    
    <div class="table-grid">
      <div v-for="table in tables" :key="table.tableId" 
           :class="['table-item', table.status === 1 ? 'occupied' : 'available']"
           @click="selectTable(table)">
        <div class="table-no">{{ table.tableNo }}</div>
        <div class="table-status">{{ table.status === 1 ? '占用' : '空闲' }}</div>
      </div>
    </div>
    
    <el-dialog title="桌台详情" v-model="showDetailModal">
      <div v-if="selectedTable">
        <p>桌台号: {{ selectedTable.tableNo }}</p>
        <p>状态: {{ selectedTable.status === 1 ? '占用' : '空闲' }}</p>
        <p v-if="selectedTable.status === 1">正在处理订单...</p>
      </div>
      <template #footer>
        <el-button @click="showDetailModal = false">关闭</el-button>
        <el-button v-if="selectedTable?.status === 1" type="primary" @click="checkoutTable">结账</el-button>
      </template>
    </el-dialog>
    
    <el-dialog title="添加桌台" v-model="showAddModal">
      <el-form :model="tableForm">
        <el-form-item label="桌台号">
          <el-input v-model="tableForm.tableNo" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showAddModal = false">取消</el-button>
        <el-button type="primary" @click="saveTable">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import api from '../utils/api'

const tables = ref([])
const searchKeyword = ref('')
const showAddModal = ref(false)
const showDetailModal = ref(false)
const selectedTable = ref(null)
const tableForm = ref({
  tableId: null,
  tableNo: ''
})

const loadTables = async () => {
  const response = await api.get('/table/list')
  if (response.code === 200) {
    tables.value = response.data
    if (searchKeyword.value) {
      tables.value = tables.value.filter(t => t.tableNo.includes(searchKeyword.value))
    }
  }
}

const selectTable = (table) => {
  selectedTable.value = table
  showDetailModal.value = true
}

const checkoutTable = async () => {
  await api.put(`/table/status?tableId=${selectedTable.value.tableId}&status=0`)
  showDetailModal.value = false
  loadTables()
}

const saveTable = async () => {
  if (tableForm.value.tableId) {
    await api.put('/table', tableForm.value)
  } else {
    await api.post('/table', { ...tableForm.value, status: 0 })
  }
  showAddModal.value = false
  loadTables()
}

onMounted(() => {
  loadTables()
})
</script>

<style scoped>
.table-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(150px, 1fr));
  gap: 20px;
}

.table-item {
  padding: 20px;
  border-radius: 10px;
  text-align: center;
  cursor: pointer;
  transition: all 0.3s;
}

.table-item.available {
  background: #e8f5e9;
  border: 2px solid #81c784;
}

.table-item.occupied {
  background: #ffebee;
  border: 2px solid #ef5350;
}

.table-no {
  font-size: 20px;
  font-weight: bold;
  color: #333;
}

.table-status {
  font-size: 14px;
  color: #666;
  margin-top: 5px;
}
</style>