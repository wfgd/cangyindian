import { reactive } from 'vue'

export const cartStore = reactive({
  items: [],
  
  addItem(dish) {
    const existing = this.items.find(item => item.dishId === dish.dishId)
    if (existing) {
      existing.quantity++
    } else {
      this.items.push({
        ...dish,
        quantity: 1
      })
    }
  },
  
  removeItem(dishId) {
    const index = this.items.findIndex(item => item.dishId === dishId)
    if (index > -1) {
      this.items.splice(index, 1)
    }
  },
  
  updateQuantity(dishId, quantity) {
    const item = this.items.find(item => item.dishId === dishId)
    if (item) {
      if (quantity <= 0) {
        this.removeItem(dishId)
      } else {
        item.quantity = quantity
      }
    }
  },
  
  getTotal() {
    return this.items.reduce((sum, item) => sum + item.price * item.quantity, 0)
  },
  
  getItemCount() {
    return this.items.reduce((sum, item) => sum + item.quantity, 0)
  },
  
  clear() {
    this.items = []
  }
})