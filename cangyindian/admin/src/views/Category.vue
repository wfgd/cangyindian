<template>
  <div>
    <el-row style="margin-bottom: 20px;">
      <el-col :span="12">
        <el-input v-model="searchKeyword" placeholder="搜索分类" @keyup.enter="loadCategories" />
      </el-col>
      <el-col :span="12" style="text-align: right;">
        <el-button type="primary" @click="showAddModal = true">添加分类</el-button>
      </el-col>
    </el-row>
    
    <el-table :data="categories" border>
      <el-table-column prop="categoryId" label="ID" />
      <el-table-column prop="categoryName" label="分类名称" />
      <el-table-column label="操作">
        <template #default="scope">
          <el-button @click="editCategory(scope.row)">编辑</el-button>
          <el-button @click="deleteCategory(scope.row)" type="danger">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <el-dialog title="添加分类" v-model="showAddModal">
      <el-form :model="categoryForm">
        <el-form-item label="分类名称">
          <el-input v-model="categoryForm.categoryName" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showAddModal = false">取消</el-button>
        <el-button type="primary" @click="saveCategory">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import api from '../utils/api'

const categories = ref([])
const searchKeyword = ref('')
const showAddModal = ref(false)
const categoryForm = ref({
  categoryId: null,
  categoryName: ''
})

const loadCategories = async () => {
  const response = await api.get('/category/list')
  if (response.code === 200) {
    categories.value = response.data
    if (searchKeyword.value) {
      categories.value = categories.value.filter(c => c.categoryName.includes(searchKeyword.value))
    }
  }
}

const saveCategory = async () => {
  if (categoryForm.value.categoryId) {
    await api.put('/category', categoryForm.value)
  } else {
    await api.post('/category', categoryForm.value)
  }
  showAddModal.value = false
  loadCategories()
}

const editCategory = (category) => {
  categoryForm.value = { ...category }
  showAddModal.value = true
}

const deleteCategory = async (category) => {
  if (confirm(`确定删除分类 "${category.categoryName}" 吗？`)) {
    await api.delete(`/category/${category.categoryId}`)
    loadCategories()
  }
}

onMounted(() => {
  loadCategories()
})
</script>