<template>
  <div class="store">
    <van-nav-bar title="门店信息" left-arrow @click-left="goBack" />
    
    <van-card>
      <template #title>餐厅简介</template>
      <template #desc>欢迎光临我们的餐厅，我们提供正宗的中式美食，环境优雅，服务周到。</template>
    </van-card>
    
    <van-cell-group>
      <van-cell title="营业时间" icon="clock-o">
        <template #right-icon>
          <span>10:00 - 22:00</span>
        </template>
      </van-cell>
      <van-cell title="门店地址" icon="map-marker">
        <template #right-icon>
          <span>北京市朝阳区xxx街道xxx号</span>
        </template>
      </van-cell>
      <van-cell title="联系电话" icon="phone">
        <template #right-icon>
          <span>138-0013-8000</span>
        </template>
      </van-cell>
    </van-cell-group>
    
    <van-card>
      <template #title>门店图片</template>
      <img src="https://neeko-copilot.bytedance.net/api/text_to_image?prompt=Chinese%20restaurant%20interior%20design&image_size=landscape_16_9" alt="门店图片" />
    </van-card>
    
    <van-card>
      <template #title>在线留言</template>
      <van-form @submit="submitMessage">
        <van-field v-model="message" type="textarea" placeholder="请输入您的留言" />
        <van-button type="primary" block native-type="submit">提交留言</van-button>
      </van-form>
    </van-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { NavBar as VanNavBar, Card as VanCard, CellGroup as VanCellGroup, Cell as VanCell, Form as VanForm, Field as VanField, Button as VanButton } from 'vant'

const router = useRouter()
const message = ref('')

const goBack = () => {
  router.back()
}

const submitMessage = () => {
  if (!message.value.trim()) {
    alert('请输入留言内容')
    return
  }
  alert('留言已提交，感谢您的反馈！')
  message.value = ''
}
</script>

<style scoped>
.store {
  padding: 20px;
}

.store img {
  width: 100%;
  height: 200px;
  object-fit: cover;
  border-radius: 8px;
}
</style>