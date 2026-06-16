<template>
  <div>
    <el-row style="margin-bottom: 20px;">
      <el-col :span="12">
        <el-input v-model="searchKeyword" placeholder="搜索菜品" @keyup.enter="loadDishes" />
      </el-col>
      <el-col :span="4">
        <el-select v-model="selectedCategory" placeholder="选择分类">
          <el-option label="全部" :value="0" />
          <el-option v-for="cat in categories" :key="cat.categoryId" :label="cat.categoryName" :value="cat.categoryId" />
        </el-select>
      </el-col>
      <el-col :span="8" style="text-align: right;">
        <el-button type="primary" @click="showAddModal = true">添加菜品</el-button>
      </el-col>
    </el-row>
    
    <el-table :data="dishes" border>
      <el-table-column prop="dishId" label="ID" />
      <el-table-column prop="dishName" label="菜品名称" />
      <el-table-column prop="categoryName" label="分类" />
      <el-table-column prop="price" label="价格" />
      <el-table-column prop="stock" label="库存" />
      <el-table-column prop="status" label="状态">
        <template #default="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
            {{ scope.row.status === 1 ? '上架' : '下架' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="remark" label="备注" />
      <el-table-column label="操作">
        <template #default="scope">
          <el-button @click="editDish(scope.row)">编辑</el-button>
          <el-button @click="toggleStatus(scope.row)" :type="scope.row.status === 1 ? 'warning' : 'success'">
            {{ scope.row.status === 1 ? '下架' : '上架' }}
          </el-button>
          <el-button @click="deleteDish(scope.row)" type="danger">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <el-dialog title="添加菜品" v-model="showAddModal">
      <el-form :model="dishForm">
        <el-form-item label="菜品名称">
          <el-input v-model="dishForm.dishName" />
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="dishForm.categoryId">
            <el-option v-for="cat in categories" :key="cat.categoryId" :label="cat.categoryName" :value="cat.categoryId" />
          </el-select>
        </el-form-item>
        <el-form-item label="价格">
          <el-input v-model="dishForm.price" type="number" />
        </el-form-item>
        <el-form-item label="库存">
          <el-input v-model="dishForm.stock" type="number" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="dishForm.remark" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showAddModal = false">取消</el-button>
        <el-button type="primary" @click="saveDish">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import api from '../utils/api'

const dishes = ref([])
const categories = ref([])
const searchKeyword = ref('')
const selectedCategory = ref(0)
const showAddModal = ref(false)
const dishForm = ref({
  dishId: null,
  dishName: '',
  categoryId: 1,
  price: 0,
  stock: 100,
  remark: ''
})

const loadDishes = async () => {
  const response = await api.get('/dish/list')
  if (response.code === 200) {
    dishes.value = response.data.map(dish => {
      const cat = categories.value.find(c => c.categoryId === dish.categoryId)
      return { ...dish, categoryName: cat?.categoryName || '未知' }
    })
    if (searchKeyword.value) {
      dishes.value = dishes.value.filter(d => d.dishName.includes(searchKeyword.value))
    }
    if (selectedCategory.value > 0) {
      dishes.value = dishes.value.filter(d => d.categoryId === selectedCategory.value)
    }
  }
}

const loadCategories = async () => {
  const response = await api.get('/category/list')
  if (response.code === 200) {
    categories.value = response.data
  }
}

const saveDish = async () => {
  if (dishForm.value.dishId) {
    await api.put('/dish', dishForm.value)
  } else {
    await api.post('/dish', dishForm.value)
  }
  showAddModal.value = false
  loadDishes()
}

const editDish = (dish) => {
  dishForm.value = { ...dish }
  showAddModal.value = true
}

const toggleStatus = async (dish) => {
  await api.put('/dish', { ...dish, status: dish.status === 1 ? 0 : 1 })
  loadDishes()
}

const deleteDish = async (dish) => {
  if (confirm(`确定删除菜品 "${dish.dishName}" 吗？`)) {
    await api.delete(`/dish/${dish.dishId}`)
    loadDishes()
  }
}

onMounted(() => {
  loadCategories()
  loadDishes()
})
</script>