<script setup>
import { ref, onMounted } from 'vue'
import { getAllTables, createTable, updateTable, deleteTable } from '@/api'

const tables = ref([])
const loading = ref(true)
const showModal = ref(false)
const isEditing = ref(false)
const currentTable = ref({ tableId: '', usageStatus: '空闲', tableType: '双人桌' })

const loadTables = async () => {
  loading.value = true
  try { tables.value = await getAllTables() }
  catch (err) { console.error(err) }
  finally { loading.value = false }
}

const openAddModal = () => {
  isEditing.value = false
  currentTable.value = { tableId: '', usageStatus: '空闲', tableType: '双人桌' }
  showModal.value = true
}

const openEditModal = (table) => {
  isEditing.value = true
  currentTable.value = { ...table }
  showModal.value = true
}

const saveTable = async () => {
  try {
    if (isEditing.value) await updateTable(currentTable.value.tableId, currentTable.value)
    else await createTable(currentTable.value)
    alert(isEditing.value ? '更新成功！' : '添加成功！')
    showModal.value = false
    loadTables()
  } catch (err) { alert('操作失败') }
}

const handleDelete = async (id) => {
  if (!confirm('确定删除？')) return
  try { await deleteTable(id); alert('删除成功'); loadTables() }
  catch (err) { alert('删除失败') }
}

const getStatusClass = (status) => {
  if (status === '空闲') return 'free'
  if (status === '占用' || status === '使用中') return 'busy'
  return 'reserved'
}

onMounted(loadTables)
</script>

<template>
  <div class="page">
    <div class="header">
      <h2>餐桌管理</h2>
      <button class="btn-add" @click="openAddModal">+ 新增餐桌</button>
    </div>
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else class="grid">
      <div v-for="table in tables" :key="table.tableId" class="table-card">
        <div class="table-icon">🪑</div>
        <h3>{{ table.tableId }}</h3>
        <div class="table-type">{{ table.tableType }}</div>
        <div class="status" :class="getStatusClass(table.usageStatus)">{{ table.usageStatus }}</div>
        <div class="actions">
          <button class="btn-edit" @click="openEditModal(table)">编辑</button>
          <button class="btn-delete" @click="handleDelete(table.tableId)">删除</button>
        </div>
      </div>
    </div>
    <div v-if="showModal" class="modal-overlay" @click="showModal=false">
      <div class="modal" @click.stop>
        <h3>{{ isEditing ? '编辑餐桌' : '新增餐桌' }}</h3>
        <form @submit.prevent="saveTable">
          <div class="form-group"><label>餐桌ID*</label><input v-model="currentTable.tableId" :disabled="isEditing" required maxlength="5"/></div>
          <div class="form-group"><label>餐桌类型*</label><select v-model="currentTable.tableType"><option>单人桌</option><option>双人桌</option><option>多人桌</option></select></div>
          <div class="form-group"><label>使用状态*</label><select v-model="currentTable.usageStatus"><option>空闲</option><option>占用</option><option>预定</option></select></div>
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
.page{padding:20px;max-width:1400px;margin:0 auto}.header{display:flex;justify-content:space-between;margin-bottom:30px}h2{color:#2c3e50;font-size:28px}.btn-add{background:linear-gradient(135deg,#667eea,#764ba2);color:#fff;border:none;padding:12px 24px;border-radius:8px;cursor:pointer;font-weight:600}.grid{display:grid;grid-template-columns:repeat(auto-fill,minmax(250px,1fr));gap:24px}.table-card{background:#fff;padding:24px;border-radius:12px;box-shadow:0 2px 8px rgba(0,0,0,.1);text-align:center;transition:transform .2s}.table-card:hover{transform:translateY(-4px)}.table-icon{font-size:48px;margin-bottom:12px}h3{color:#2c3e50;margin:8px 0}.table-type{color:#666;font-size:14px;margin-bottom:12px}.status{padding:6px 16px;border-radius:12px;font-size:14px;font-weight:600;display:inline-block;margin-bottom:16px}.status.free{background:#c8e6c9;color:#2e7d32}.status.busy{background:#ffccbc;color:#d84315}.status.reserved{background:#fff9c4;color:#f57f17}.actions{display:flex;gap:8px;justify-content:center}.btn-edit,.btn-delete{padding:6px 16px;border:none;border-radius:6px;cursor:pointer}.btn-edit{background:#2196f3;color:#fff}.btn-delete{background:#f44336;color:#fff}.modal-overlay{position:fixed;top:0;left:0;right:0;bottom:0;background:rgba(0,0,0,.5);display:flex;align-items:center;justify-content:center;z-index:1000}.modal{background:#fff;padding:30px;border-radius:12px;width:90%;max-width:500px}.modal h3{margin:0 0 24px;color:#2c3e50}.form-group{margin-bottom:20px}.form-group label{display:block;margin-bottom:8px;color:#555;font-weight:500}.form-group input,.form-group select{width:100%;padding:10px;border:1px solid #ddd;border-radius:6px;box-sizing:border-box}.form-actions{display:flex;justify-content:flex-end;gap:12px;margin-top:24px}.btn-cancel,.btn-submit{padding:10px 24px;border:none;border-radius:6px;cursor:pointer;font-weight:600}.btn-cancel{background:#e0e0e0;color:#666}.btn-submit{background:linear-gradient(135deg,#667eea,#764ba2);color:#fff}.loading{text-align:center;padding:40px}
</style>