<script setup>
import { ref, onMounted } from 'vue'
import { getAllOrders, createOrder, updateOrder, deleteOrder } from '@/api'

const orders = ref([])
const loading = ref(true)
const showModal = ref(false)
const isEditing = ref(false)
const currentOrder = ref({ orderId: '', customerId: '', tableId: '', employeeId: '', consumptionAmount: 0, payStatus: '未支付' })

const loadOrders = async () => {
  loading.value = true
  try { orders.value = await getAllOrders() }
  catch (err) { console.error(err) }
  finally { loading.value = false }
}

const openAddModal = () => {
  isEditing.value = false
  currentOrder.value = { orderId: '', customerId: '', tableId: '', employeeId: '', consumptionAmount: 0, payStatus: '未支付', orderTime: new Date().toISOString().slice(0,16) }
  showModal.value = true
}

const openEditModal = (order) => {
  isEditing.value = true
  currentOrder.value = { ...order, orderTime: order.orderTime?.slice(0,16) }
  showModal.value = true
}

const saveOrder = async () => {
  try {
    if (isEditing.value) await updateOrder(currentOrder.value.orderId, currentOrder.value)
    else await createOrder(currentOrder.value)
    alert(isEditing.value ? '订单更新成功！' : '订单创建成功！')
    showModal.value = false
    loadOrders()
  } catch (err) { alert('操作失败：' + err.message) }
}

const handleDelete = async (id) => {
  if (!confirm('确定删除？')) return
  try { await deleteOrder(id); alert('删除成功'); loadOrders() }
  catch (err) { alert('删除失败') }
}

onMounted(loadOrders)
</script>

<template>
  <div class="page">
    <div class="header">
      <h2>订单管理</h2>
      <button class="btn-add" @click="openAddModal">+ 新增订单</button>
    </div>
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else class="table-container">
      <table class="data-table">
        <thead><tr><th>订单号</th><th>时间</th><th>金额</th><th>餐桌</th><th>员工</th><th>顾客</th><th>状态</th><th>操作</th></tr></thead>
        <tbody>
          <tr v-for="order in orders" :key="order.orderId">
            <td>{{ order.orderId }}</td>
            <td>{{ order.orderTime }}</td>
            <td class="price">¥{{ order.consumptionAmount }}</td>
            <td>{{ order.tableId }}</td>
            <td>{{ order.employeeId }}</td>
            <td>{{ order.customerId }}</td>
            <td><span :class="'badge ' + (order.payStatus === '已支付' ? 'paid' : 'unpaid')">{{ order.payStatus }}</span></td>
            <td class="actions">
              <button class="btn-edit" @click="openEditModal(order)">编辑</button>
              <button class="btn-delete" @click="handleDelete(order.orderId)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <div v-if="showModal" class="modal-overlay" @click="showModal=false">
      <div class="modal" @click.stop>
        <h3>{{ isEditing ? '编辑订单' : '新增订单' }}</h3>
        <form @submit.prevent="saveOrder">
          <div class="form-group"><label>订单号*</label><input v-model="currentOrder.orderId" :disabled="isEditing" required maxlength="15"/></div>
          <div class="form-group"><label>顾客ID*</label><input v-model="currentOrder.customerId" required maxlength="10"/></div>
          <div class="form-group"><label>餐桌ID*</label><input v-model="currentOrder.tableId" required maxlength="5"/></div>
          <div class="form-group"><label>员工ID*</label><input v-model="currentOrder.employeeId" required maxlength="8"/></div>
          <div class="form-group"><label>金额*</label><input v-model.number="currentOrder.consumptionAmount" type="number" step="0.01" required/></div>
          <div class="form-group"><label>时间*</label><input v-model="currentOrder.orderTime" type="datetime-local" required/></div>
          <div class="form-group"><label>支付状态*</label><select v-model="currentOrder.payStatus"><option>未支付</option><option>已支付</option><option>已取消</option></select></div>
          <div class="form-actions">
            <button type="button" class="btn-cancel" @click="showModal=false">取消</button>
            <button type="submit" class="btn-submit">保存</button>
          </div>
        </form>
      </div>
    </div>
  </div>
</template>

<style scoped>
.page{padding:20px;max-width:1400px;margin:0 auto}.header{display:flex;justify-content:space-between;margin-bottom:30px}h2{color:#2c3e50;font-size:28px}.btn-add{background:linear-gradient(135deg,#667eea,#764ba2);color:#fff;border:none;padding:12px 24px;border-radius:8px;cursor:pointer;font-weight:600;transition:transform .2s}.btn-add:hover{transform:translateY(-2px);box-shadow:0 4px 12px rgba(102,126,234,.4)}.table-container{background:#fff;border-radius:12px;box-shadow:0 2px 8px rgba(0,0,0,.1);overflow:hidden}.data-table{width:100%;border-collapse:collapse}.data-table thead{background:linear-gradient(135deg,#667eea,#764ba2);color:#fff}.data-table th{padding:16px;text-align:left;font-weight:600}.data-table td{padding:16px;border-bottom:1px solid #f0f0f0}.data-table tbody tr:hover{background:#f8f9ff}.badge{padding:4px 12px;border-radius:12px;font-size:13px}.badge.paid{background:#c8e6c9;color:#2e7d32}.badge.unpaid{background:#ffccbc;color:#d84315}.price{color:#4caf50;font-weight:600}.actions{display:flex;gap:8px}.btn-edit,.btn-delete{padding:6px 16px;border:none;border-radius:6px;cursor:pointer}.btn-edit{background:#2196f3;color:#fff}.btn-edit:hover{background:#1976d2}.btn-delete{background:#f44336;color:#fff}.btn-delete:hover{background:#d32f2f}.modal-overlay{position:fixed;top:0;left:0;right:0;bottom:0;background:rgba(0,0,0,.5);display:flex;align-items:center;justify-content:center;z-index:1000}.modal{background:#fff;padding:30px;border-radius:12px;width:90%;max-width:500px}.modal h3{margin:0 0 24px;color:#2c3e50}.form-group{margin-bottom:20px}.form-group label{display:block;margin-bottom:8px;color:#555;font-weight:500}.form-group input,.form-group select{width:100%;padding:10px;border:1px solid #ddd;border-radius:6px;box-sizing:border-box}.form-actions{display:flex;justify-content:flex-end;gap:12px;margin-top:24px}.btn-cancel,.btn-submit{padding:10px 24px;border:none;border-radius:6px;cursor:pointer;font-weight:600}.btn-cancel{background:#e0e0e0;color:#666}.btn-submit{background:linear-gradient(135deg,#667eea,#764ba2);color:#fff}.loading{text-align:center;padding:40px;font-size:18px;color:#666}
</style>