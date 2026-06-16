<template>
  <div class="reserve">
    <van-nav-bar title="预约订座" left-arrow @click-left="goBack" />
    
    <div class="reserve-form">
      <van-cell-group inset>
        <van-field
          v-model="reserveDate"
          label="选择日期"
          placeholder="请选择日期"
          is-link
          readonly
          @click="showDatePicker = true"
        />
        <van-field
          v-model="reserveTime"
          label="选择时间"
          placeholder="请选择时间"
          is-link
          readonly
          @click="showTimePicker = true"
        />
        <van-field
          v-model="selectedTableText"
          label="选择桌台"
          placeholder="请选择桌台"
          is-link
          readonly
          @click="showTablePicker = true"
        />
        <van-field
          v-model="remark"
          label="备注"
          placeholder="请输入备注（选填）"
          type="textarea"
          rows="2"
          autosize
        />
      </van-cell-group>

      <div class="submit-btn">
        <van-button type="primary" block round size="large" @click="submitReserve">提交预约</van-button>
      </div>
    </div>

    <!-- 日期选择 -->
    <van-popup v-model:show="showDatePicker" position="bottom" round>
      <van-date-picker
        v-model="selectedDate"
        columns-type="['year', 'month', 'day']"
        title="选择日期"
        :min-date="minDate"
        @confirm="confirmDate"
        @cancel="showDatePicker = false"
      />
    </van-popup>

    <!-- 时间选择 -->
    <van-popup v-model:show="showTimePicker" position="bottom" round>
      <van-picker
        :columns="timeOptions"
        title="选择时间"
        @confirm="confirmTime"
        @cancel="showTimePicker = false"
      />
    </van-popup>

    <!-- 桌台选择 -->
    <van-popup v-model:show="showTablePicker" position="bottom" round>
      <van-picker
        :columns="tableColumns"
        title="选择桌台"
        @confirm="confirmTable"
        @cancel="showTablePicker = false"
      />
    </van-popup>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { useRouter } from 'vue-router'
import {
  NavBar as VanNavBar,
  CellGroup as VanCellGroup,
  Cell as VanCell,
  Field as VanField,
  Button as VanButton,
  DatePicker as VanDatePicker,
  Picker as VanPicker,
  Popup as VanPopup
} from 'vant'
import api from '../utils/api'

const router = useRouter()

const reserveDate = ref('')
const reserveTime = ref('')
const selectedTableId = ref(null)
const selectedTableText = ref('')
const remark = ref('')
const tables = ref([])
const showDatePicker = ref(false)
const showTimePicker = ref(false)
const showTablePicker = ref(false)
const selectedDate = ref(['2026', '06', '16'])
const minDate = new Date(2020, 0, 1)

const timeOptions = [
  '10:00', '10:30', '11:00', '11:30', '12:00', '12:30',
  '13:00', '13:30', '14:00', '17:00', '17:30', '18:00',
  '18:30', '19:00', '19:30', '20:00', '20:30', '21:00'
]

const tableColumns = computed(() => {
  return tables.value.map(t => ({
    text: `${t.tableNo}（${t.status === 0 ? '空闲' : '已占用'}）`,
    value: t.tableId
  }))
})

const goBack = () => {
  router.back()
}

const confirmDate = ({ selectedValues }) => {
  reserveDate.value = selectedValues.join('-')
  showDatePicker.value = false
}

const confirmTime = ({ selectedValues }) => {
  reserveTime.value = selectedValues[0]
  showTimePicker.value = false
}

const confirmTable = ({ selectedValues }) => {
  const tableId = selectedValues[0]
  const table = tables.value.find(t => t.tableId === tableId)
  if (table) {
    selectedTableId.value = tableId
    selectedTableText.value = table.tableNo
  }
  showTablePicker.value = false
}

const loadTables = async () => {
  try {
    const response = await api.get('/table/list')
    if (response.code === 200) {
      tables.value = response.data.filter(t => t.status === 0)
    }
  } catch (error) {
    console.error('加载桌台失败:', error)
  }
}

const submitReserve = async () => {
  const user = JSON.parse(localStorage.getItem('user') || '{}')
  if (!user.userId) {
    alert('请先登录')
    router.push('/login')
    return
  }

  if (!reserveDate.value || !reserveTime.value || !selectedTableId.value) {
    alert('请填写完整信息')
    return
  }

  try {
    const reserveDTO = {
      userId: user.userId,
      tableId: selectedTableId.value,
      reserveTime: `${reserveDate.value}T${reserveTime.value}:00`,
      remark: remark.value
    }

    const response = await api.post('/reserve', reserveDTO)
    if (response.code === 200) {
      alert('预约成功')
      router.push('/')
    } else {
      alert(response.message)
    }
  } catch (error) {
    console.error('提交预约失败:', error)
    alert('预约失败，请稍后重试')
  }
}

onMounted(() => {
  loadTables()
})
</script>

<style scoped>
.reserve {
  min-height: 100vh;
  background: #f7f8fa;
  padding-bottom: 40px;
}

.reserve-form {
  padding: 16px;
}

.submit-btn {
  margin-top: 40px;
  padding: 0 16px;
}
</style>