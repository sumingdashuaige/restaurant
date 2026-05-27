<script setup>
import { ref, onMounted } from 'vue'
import { getAllComments, createComment, updateComment, deleteComment } from '@/api'

const comments = ref([])
const loading = ref(true)
const showModal = ref(false)
const isEditing = ref(false)
const currentComment = ref({ commentId: '', orderId: '', commentContent: '', starRating: 5, commentTime: '' })

const loadComments = async () => {
  loading.value = true
  try { comments.value = await getAllComments() }
  catch (err) { console.error(err) }
  finally { loading.value = false }
}

const openAddModal = () => {
  isEditing.value = false
  currentComment.value = { commentId: '', orderId: '', commentContent: '', starRating: 5, commentTime: new Date().toISOString().slice(0,16) }
  showModal.value = true
}

const openEditModal = (comment) => {
  isEditing.value = true
  currentComment.value = { ...comment, commentTime: comment.commentTime?.slice(0,16) }
  showModal.value = true
}

const saveComment = async () => {
  try {
    if (isEditing.value) await updateComment(currentComment.value.commentId, currentComment.value)
    else await createComment(currentComment.value)
    alert(isEditing.value ? '更新成功！' : '添加成功！')
    showModal.value = false
    loadComments()
  } catch (err) { alert('操作失败') }
}

const handleDelete = async (id) => {
  if (!confirm('确定删除？')) return
  try { await deleteComment(id); alert('删除成功'); loadComments() }
  catch (err) { alert('删除失败') }
}

const renderStars = (rating) => '⭐'.repeat(rating)

onMounted(loadComments)
</script>

<template>
  <div class="page">
    <div class="header">
      <h2>评论管理</h2>
      <button class="btn-add" @click="openAddModal">+ 新增评论</button>
    </div>
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else class="grid">
      <div v-for="comment in comments" :key="comment.commentId" class="comment-card">
        <div class="stars">{{ renderStars(comment.starRating) }} {{ comment.starRating }}/5</div>
        <p class="content">{{ comment.commentContent }}</p>
        <div class="meta">订单: {{ comment.orderId }}</div>
        <div class="meta">时间: {{ comment.commentTime }}</div>
        <div class="actions">
          <button class="btn-edit" @click="openEditModal(comment)">编辑</button>
          <button class="btn-delete" @click="handleDelete(comment.commentId)">删除</button>
        </div>
      </div>
    </div>
    <div v-if="showModal" class="modal-overlay" @click="showModal=false">
      <div class="modal" @click.stop>
        <h3>{{ isEditing ? '编辑评论' : '新增评论' }}</h3>
        <form @submit.prevent="saveComment">
          <div class="form-group"><label>评论ID*</label><input v-model="currentComment.commentId" :disabled="isEditing" required maxlength="15"/></div>
          <div class="form-group"><label>订单ID*</label><input v-model="currentComment.orderId" required maxlength="15"/></div>
          <div class="form-group"><label>评论内容*</label><textarea v-model="currentComment.commentContent" required rows="4"></textarea></div>
          <div class="form-group"><label>星级*</label><select v-model.number="currentComment.starRating"><option :value="1">1星</option><option :value="2">2星</option><option :value="3">3星</option><option :value="4">4星</option><option :value="5">5星</option></select></div>
          <div class="form-group"><label>时间*</label><input v-model="currentComment.commentTime" type="datetime-local" required/></div>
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
.page{padding:20px;max-width:1400px;margin:0 auto}.header{display:flex;justify-content:space-between;margin-bottom:30px}h2{color:#2c3e50;font-size:28px}.btn-add{background:linear-gradient(135deg,#667eea,#764ba2);color:#fff;border:none;padding:12px 24px;border-radius:8px;cursor:pointer;font-weight:600}.grid{display:grid;grid-template-columns:repeat(auto-fill,minmax(300px,1fr));gap:24px}.comment-card{background:#fff;padding:24px;border-radius:12px;box-shadow:0 2px 8px rgba(0,0,0,.1);transition:transform .2s}.comment-card:hover{transform:translateY(-4px)}.stars{font-size:20px;margin-bottom:12px;color:#ffa726}.content{color:#333;margin:12px 0;line-height:1.6}.meta{color:#999;font-size:13px;margin:4px 0}.actions{display:flex;gap:8px;margin-top:16px}.btn-edit,.btn-delete{padding:6px 16px;border:none;border-radius:6px;cursor:pointer;color:#fff}.btn-edit{background:#2196f3}.btn-delete{background:#f44336}.modal-overlay{position:fixed;top:0;left:0;right:0;bottom:0;background:rgba(0,0,0,.5);display:flex;align-items:center;justify-content:center;z-index:1000}.modal{background:#fff;padding:30px;border-radius:12px;width:90%;max-width:500px}.modal h3{margin:0 0 24px;color:#2c3e50}.form-group{margin-bottom:20px}.form-group label{display:block;margin-bottom:8px;color:#555;font-weight:500}.form-group input,.form-group select,.form-group textarea{width:100%;padding:10px;border:1px solid #ddd;border-radius:6px;box-sizing:border-box;font-family:inherit}.form-actions{display:flex;justify-content:flex-end;gap:12px;margin-top:24px}.btn-cancel,.btn-submit{padding:10px 24px;border:none;border-radius:6px;cursor:pointer;font-weight:600}.btn-cancel{background:#e0e0e0;color:#666}.btn-submit{background:linear-gradient(135deg,#667eea,#764ba2);color:#fff}.loading{text-align:center;padding:40px}
</style>