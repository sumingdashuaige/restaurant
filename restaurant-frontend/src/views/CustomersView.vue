<script setup>
import { ref, onMounted } from 'vue'
import { getAllCustomers, createCustomer, updateCustomer, deleteCustomer, getCustomerOrders } from '@/api'

const customers = ref([])
const loading = ref(true)
const showModal = ref(false)
const showOrdersModal = ref(false)
const isEditing = ref(false)
const currentCustomer = ref({ customerId: '', name: '', phone: '', email: '', gender: '男', password: '' })
const customerOrders = ref([])

const loadCustomers = async () => {
  loading.value = true
  try { customers.value = await getAllCustomers() }
  catch (err) { console.error(err) }
  finally { loading.value = false }
}

const openAddModal = () => {
  isEditing.value = false
  currentCustomer.value = { customerId: '', name: '', phone: '', email: '', gender: '男', password: '' }
  showModal.value = true
}

const openEditModal = (customer) => {
  isEditing.value = true
  currentCustomer.value = { ...customer, password: '' }
  showModal.value = true
}

const saveCustomer = async () => {
  try {
    if (isEditing.value) await updateCustomer(currentCustomer.value.customerId, currentCustomer.value)
    else await createCustomer(currentCustomer.value)
    alert(isEditing.value ? '更新成功！' : '添加成功！')
    showModal.value = false
    loadCustomers()
  } catch (err) { alert('操作失败') }
}

const handleDelete = async (id) => {
  if (!confirm('确定删除？')) return
  try { await deleteCustomer(id); alert('删除成功'); loadCustomers() }
  catch (err) { alert('删除失败') }
}

const viewOrders = async (customerId) => {
  try {
    customerOrders.value = await getCustomerOrders(customerId)
    showOrdersModal.value = true
  } catch (err) { alert('加载订单失败') }
}

onMounted(loadCustomers)
</script>

<template>
  <div class="page">
    <div class="header">
      <h2>顾客管理</h2>
      <button class="btn-add" @click="openAddModal">+ 新增顾客</button>
    </div>
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else class="table-container">
      <table class="data-table">
        <thead><tr><th>顾客ID</th><th>姓名</th><th>电话</th><th>邮箱</th><th>性别</th><th>操作</th></tr></thead>
        <tbody>
          <tr v-for="customer in customers" :key="customer.customerId">
            <td>{{ customer.customerId }}</td>
            <td>{{ customer.name }}</td>
            <td>{{ customer.phone }}</td>
            <td>{{ customer.email }}</td>
            <td>{{ customer.gender }}</td>
            <td class="actions">
              <button class="btn-view" @click="viewOrders(customer.customerId)">订单</button>
              <button class="btn-edit" @click="openEditModal(customer)">编辑</button>
              <button class="btn-delete" @click="handleDelete(customer.customerId)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <div v-if="showModal" class="modal-overlay" @click="showModal=false">
      <div class="modal" @click.stop>
        <h3>{{ isEditing ? '编辑顾客' : '新增顾客' }}</h3>
        <form @submit.prevent="saveCustomer">
          <div class="form-group"><label>顾客ID*</label><input v-model="currentCustomer.customerId" :disabled="isEditing" required maxlength="10"/></div>
          <div class="form-group"><label>姓名*</label><input v-model="currentCustomer.name" required/></div>
          <div class="form-group"><label>电话</label><input v-model="currentCustomer.phone"></div>
          <div class="form-group"><label>邮箱</label><input v-model="currentCustomer.email" type="email"/></div>
          <div class="form-group"><label>性别*</label><select v-model="currentCustomer.gender"><option>男</option><option>女</option></select></div>
          <div class="form-group"><label>密码{{ isEditing ? '(留空则不修改)' : '*' }}</label><input v-model="currentCustomer.password" type="password" :required="!isEditing"/></div>
          <div class="form-actions">
            <button type="button" class="btn-cancel" @click="showModal=false">取消</button>
            <button type="submit" class="btn-submit">保存</button>
          </div>
        </form>
      </div>
    </div>
    <div v-if="showOrdersModal" class="modal-overlay" @click="showOrdersModal=false">
      <div class="modal" @click.stop>
        <h3>顾客订单</h3>
        <div v-if="customerOrders.length === 0">暂无订单</div>
        <div v-else>
          <div v-for="order in customerOrders" :key="order.orderId" class="order-item">
            <strong>{{ order.orderId }}</strong> - ¥{{ order.consumptionAmount }} - {{ order.payStatus }}
          </div>
        </div>
        <button class="btn-cancel" @click="showOrdersModal=false" style="margin-top:20px">关闭</button>
      </div>
    </div>
  </div>
</template>

<style scoped>
.page{padding:20px;max-width:1400px;margin:0 auto}.header{display:flex;justify-content:space-between;margin-bottom:30px}h2{color:#2c3e50;font-size:28px}.btn-add{background:linear-gradient(135deg,#667eea,#764ba2);color:#fff;border:none;padding:12px 24px;border-radius:8px;cursor:pointer;font-weight:600}.table-container{background:#fff;border-radius:12px;box-shadow:0 2px 8px rgba(0,0,0,.1);overflow:hidden}.data-table{width:100%;border-collapse:collapse}.data-table thead{background:linear-gradient(135deg,#667eea,#764ba2);color:#fff}.data-table th{padding:16px;text-align:left;font-weight:600}.data-table td{padding:16px;border-bottom:1px solid #f0f0f0}.data-table tbody tr:hover{background:#f8f9ff}.actions{display:flex;gap:8px}.btn-view,.btn-edit,.btn-delete{padding:6px 16px;border:none;border-radius:6px;cursor:pointer;color:#fff}.btn-view{background:#4caf50}.btn-edit{background:#2196f3}.btn-delete{background:#f44336}.modal-overlay{position:fixed;top:0;left:0;right:0;bottom:0;background:rgba(0,0,0,.5);display:flex;align-items:center;justify-content:center;z-index:1000}.modal{background:#fff;padding:30px;border-radius:12px;width:90%;max-width:500px;max-height:80vh;overflow-y:auto}.modal h3{margin:0 0 24px;color:#2c3e50}.form-group{margin-bottom:20px}.form-group label{display:block;margin-bottom:8px;color:#555;font-weight:500}.form-group input,.form-group select{width:100%;padding:10px;border:1px solid #ddd;border-radius:6px;box-sizing:border-box}.form-actions{display:flex;justify-content:flex-end;gap:12px;margin-top:24px}.btn-cancel,.btn-submit{padding:10px 24px;border:none;border-radius:6px;cursor:pointer;font-weight:600}.btn-cancel{background:#e0e0e0;color:#666}.btn-submit{background:linear-gradient(135deg,#667eea,#764ba2);color:#fff}.order-item{padding:12px;background:#f5f5f5;border-radius:6px;margin-bottom:8px}.loading{text-align:center;padding:40px}
</style>