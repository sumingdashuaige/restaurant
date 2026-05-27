<script setup>
import { ref, onMounted } from 'vue'
import { testConnection } from '@/api'


const role = ref(localStorage.getItem('role') || 'employee') // 获取当前用户角色


const backendStatus = ref('检测中...')

onMounted(async () => {
  try {
    await testConnection()
    backendStatus.value = '✅ 已连接'
  } catch {
    backendStatus.value = '❌ 未连接'
  }
})
</script>

<template>
  <div class="home">
    <h1>🍽️ 餐厅管理系统</h1>
    <p class="subtitle">Restaurant Management System</p>
    <div class="status">后端状态: {{ backendStatus }}</div>
    <div class="features">

      <div class="feature-card">
        <div class="icon">🍜</div>
        <h3>菜品管理</h3>
        <p>管理菜品信息、价格和分类</p>
        <router-link to="/dishes" class="btn">进入</router-link>
      </div>

      <div class="feature-card">
        <div class="icon">📋</div>
        <h3>订单管理</h3>
        <p>查看和管理所有订单</p>
        <router-link to="/orders" class="btn">进入</router-link>

      </div>

      <div class="feature-card">
        <div class="icon">🪑</div>
        <h3>餐桌管理</h3>
        <p>管理餐桌状态和类型</p>
        <router-link to="/tables" class="btn">进入</router-link>
      </div>

      <div class="feature-card">
        <div class="icon">👥</div>
        <h3>顾客管理</h3>
        <p>管理顾客信息和订单历史</p>
        <router-link to="/customers" class="btn">进入</router-link>
      </div>

      <div class="feature-card">
        <div class="icon">👨‍💼</div>
        <h3>员工管理</h3>
        <p>管理员工信息和工作记录</p>
        <router-link to="/employees" class="btn">进入</router-link>
      </div>

      <div class="feature-card">
        <div class="icon">⭐</div>
        <h3>评论管理</h3>
        <p>查看和管理顾客评论</p>
        <router-link to="/comments" class="btn">进入</router-link>
      </div>

      
        
      

    </div>

    

  </div>
</template>

<style scoped>
.home { padding: 40px; text-align: center; }
h1 { font-size: 48px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); -webkit-background-clip: text; -webkit-text-fill-color: transparent; margin-bottom: 10px; }
.subtitle { font-size: 20px; color: #666; margin-bottom: 30px; }
.status { font-size: 18px; padding: 12px 24px; background: #f0f0f0; border-radius: 8px; display: inline-block; margin-bottom: 40px; }
.features { display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 24px; max-width: 1200px; margin: 0 auto; }
.feature-card { background: white; padding: 30px; border-radius: 12px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); transition: transform 0.2s; }
.feature-card:hover { transform: translateY(-4px); box-shadow: 0 4px 16px rgba(0,0,0,0.15); }
.icon { font-size: 48px; margin-bottom: 16px; }
.feature-card h3 { color: #2c3e50; margin-bottom: 8px; }
.feature-card p { color: #666; font-size: 14px; }

</style>
