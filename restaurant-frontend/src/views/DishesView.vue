<script setup>
import { ref, onMounted, computed } from 'vue'
import { getAllDishes, createDish, updateDish, deleteDish } from '@/api'

const role = ref(localStorage.getItem('role') || 'employee') // 获取当前用户角色

const dishes = ref([])
const loading = ref(true)
const error = ref(null)
const showModal = ref(false)
const isEditing = ref(false)
const currentDish = ref({
  dishId: '',
  dishName: '',
  dishCategory: '',
  price: 0,
  costPrice: 0
})

const categories = ['热菜', '凉菜', '汤类', '主食', '甜品', '饮品']

const calculateProfit = (dish) => {
  return (dish.price - dish.costPrice).toFixed(2)
}

const loadDishes = async () => {
  try {
    loading.value = true
    dishes.value = await getAllDishes()
  } catch (err) {
    error.value = '加载菜品数据失败'
    console.error(err)
  } finally {
    loading.value = false
  }
}

const openAddModal = () => {
  isEditing.value = false
  currentDish.value = {
    dishId: '',
    dishName: '',
    dishCategory: '热菜',
    price: 0,
    costPrice: 0
  }
  showModal.value = true
}

const openEditModal = (dish) => {
  isEditing.value = true
  currentDish.value = { ...dish }
  showModal.value = true
}

const closeModal = () => {
  showModal.value = false
}

const saveDish = async () => {
  try {
    if (isEditing.value) {
      await updateDish(currentDish.value.dishId, currentDish.value)
      alert('菜品更新成功！')
    } else {
      await createDish(currentDish.value)
      alert('菜品添加成功！')
    }
    closeModal()
    loadDishes()
  } catch (err) {
    alert('操作失败：' + (err.response?.data?.message || err.message))
  }
}

const handleDelete = async (dishId) => {
  if (!confirm('确定要删除这个菜品吗？')) return
  try {
    await deleteDish(dishId)
    alert('菜品删除成功！')
    loadDishes()
  } catch (err) {
    alert('删除失败：' + (err.response?.data?.message || err.message))
  }
}

onMounted(() => loadDishes())
</script>

<template>
  <div class="dishes">
    <div class="header">
      <h2>菜品管理</h2>
      <button class="btn-add" @click="openAddModal">+ 新增菜品</button>
    </div>
    
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else-if="error" class="error">{{ error }}</div>
    <div v-else class="table-container">
      <table class="data-table">
        <thead>
          <tr>
            <th>菜品编号</th>
            <th>菜品名称</th>
            <th>分类</th>
            <th>售价</th>

            <th  v-if="role === 'employee'">成本</th>
            <th  v-if="role === 'employee'">利润</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="dish in dishes" :key="dish.dishId">
            <td>{{ dish.dishId }}</td>
            <td>{{ dish.dishName }}</td>
            <td><span class="badge">{{ dish.dishCategory }}</span></td>
            <td class="price">¥{{ dish.price?.toFixed(2) }}</td>
            <td class="cost" v-if="role === 'employee'" >¥{{ dish.costPrice?.toFixed(2) }}</td>
            <td class="profit" v-if="role === 'employee'" >¥{{ calculateProfit(dish) }}</td>
            <td class="actions">
              <button class="btn-edit" @click="openEditModal(dish)">编辑</button>
              <button class="btn-delete" @click="handleDelete(dish.dishId)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div v-if="showModal" class="modal-overlay" @click="closeModal">
      <div class="modal" @click.stop>
        <h3>{{ isEditing ? '编辑菜品' : '新增菜品' }}</h3>
        <form @submit.prevent="saveDish">
          <div class="form-group">
            <label>菜品编号 *</label>
            <input v-model="currentDish.dishId" :disabled="isEditing" required maxlength="6" />
          </div>
          <div class="form-group">
            <label>菜品名称 *</label>
            <input v-model="currentDish.dishName" required maxlength="30" />
          </div>
          <div class="form-group">
            <label>分类 *</label>
            <select v-model="currentDish.dishCategory" required>
              <option v-for="cat in categories" :key="cat" :value="cat">{{ cat }}</option>
            </select>
          </div>
          <div class="form-row">
            <div class="form-group">
              <label>售价 *</label>
              <input v-model.number="currentDish.price" type="number" step="0.01" required />
            </div>
            <div class="form-group">
              <label>成本 *</label>
              <input v-model.number="currentDish.costPrice" type="number" step="0.01" required />
            </div>
          </div>
          <div class="form-actions">
            <button type="button" class="btn-cancel" @click="closeModal">取消</button>
            <button type="submit" class="btn-submit">保存</button>
          </div>
        </form>
      </div>
    </div>
  </div>
</template>

<style scoped>
.dishes { padding: 20px; max-width: 1400px; margin: 0 auto; }
.header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 30px; }
h2 { color: #2c3e50; font-size: 28px; margin: 0; }
.btn-add { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; border: none; padding: 12px 24px; border-radius: 8px; cursor: pointer; font-size: 16px; font-weight: 600; transition: transform 0.2s; }
.btn-add:hover { transform: translateY(-2px); box-shadow: 0 4px 12px rgba(102, 126, 234, 0.4); }
.table-container { background: white; border-radius: 12px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); overflow: hidden; }
.data-table { width: 100%; border-collapse: collapse; }
.data-table thead { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; }
.data-table th { padding: 16px; text-align: left; font-weight: 600; }
.data-table td { padding: 16px; border-bottom: 1px solid #f0f0f0; }
.data-table tbody tr:hover { background: #f8f9ff; }
.badge { background: #e3f2fd; color: #1976d2; padding: 4px 12px; border-radius: 12px; font-size: 13px; }
.price { color: #4caf50; font-weight: 600; }
.cost { color: #ff9800; font-weight: 600; }
.profit { color: #2196f3; font-weight: 600; }
.actions { display: flex; gap: 8px; }
.btn-edit, .btn-delete { padding: 6px 16px; border: none; border-radius: 6px; cursor: pointer; transition: all 0.2s; }
.btn-edit { background: #2196f3; color: white; }
.btn-edit:hover { background: #1976d2; }
.btn-delete { background: #f44336; color: white; }
.btn-delete:hover { background: #d32f2f; }
.modal-overlay { position: fixed; top: 0; left: 0; right: 0; bottom: 0; background: rgba(0,0,0,0.5); display: flex; align-items: center; justify-content: center; z-index: 1000; }
.modal { background: white; padding: 30px; border-radius: 12px; width: 90%; max-width: 500px; }
.modal h3 { margin: 0 0 24px 0; color: #2c3e50; }
.form-group { margin-bottom: 20px; }
.form-group label { display: block; margin-bottom: 8px; color: #555; font-weight: 500; }
.form-group input, .form-group select { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 6px; box-sizing: border-box; }
.form-group input:focus, .form-group select:focus { outline: none; border-color: #667eea; }
.form-row { display: grid; grid-template-columns: 1fr 1fr; gap: 16px; }
.form-actions { display: flex; justify-content: flex-end; gap: 12px; margin-top: 24px; }
.btn-cancel, .btn-submit { padding: 10px 24px; border: none; border-radius: 6px; cursor: pointer; font-weight: 600; }
.btn-cancel { background: #e0e0e0; color: #666; }
.btn-submit { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; }
.loading, .error { text-align: center; padding: 40px; font-size: 18px; }
.error { color: #f44336; }
</style>

