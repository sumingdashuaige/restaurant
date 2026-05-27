<script setup>
import { RouterLink, RouterView } from 'vue-router'


import { useRouter } from 'vue-router'
const router = useRouter()
const handleLogout = () => {
  // 清除登录状态
  localStorage.removeItem('token')
  localStorage.removeItem('role')
  localStorage.removeItem('user')
  localStorage.clear()  // 清空所有 localStorage
  document.body.classList.remove('role-employee', 'role-customer') // 清掉类名
  
  router.push('/login')// 跳转到登录页
  
  alert('已退出登录')
}


</script>

<template>
  <div id="app">
    <header>
      <div class="header-content">
        <h1>🍽️ 餐厅管理系统</h1>
        <nav>
          <RouterLink to="/">首页</RouterLink>
          <RouterLink to="/dishes">菜品管理</RouterLink>
          <RouterLink to="/orders">订单管理</RouterLink>
          <RouterLink to="/tables">餐桌管理</RouterLink>
          <RouterLink to="/customers">顾客管理</RouterLink>
          <RouterLink to="/employees">员工管理</RouterLink>
          <RouterLink to="/comments">评论管理</RouterLink>
        </nav>
      </div>
    </header>

    <main>
      <RouterView />
    </main>
    

    <button @click="handleLogout" class="logout-btn">退出登录</button>


    <footer>
      <p> 2025 餐厅管理系统</p>
    </footer>
  </div>
</template>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
  background-color: #f5f5f5;
  color: #333;
}

#app {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

header {
  background: linear-gradient(135deg, #667eea 0%, #33a057 100%);
  color: white;
  padding: 1rem 0;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
}

.header-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 2rem;
}

h1 {
  font-size: 2rem;
  margin-bottom: 1rem;
}

nav {
  display: flex;
  gap: 1.5rem;
  flex-wrap: wrap;
}

nav a {
  color: white;
  text-decoration: none;
  padding: 0.5rem 1rem;
  border-radius: 5px;
  transition: all 0.3s ease;
  font-weight: 500;
}

nav a:hover {
  background-color: rgba(255, 255, 255, 0.2);
}

nav a.router-link-active {
  background-color: rgba(255, 255, 255, 0.3);
  font-weight: 600;
}

main {
  flex: 1;
  max-width: 1200px;
  width: 100%;
  margin: 2rem auto;
  padding: 0 2rem;
}

footer {
  background-color: #333;
  color: white;
  text-align: center;
  padding: 1.5rem;
  margin-top: 2rem;
}

/* 通用样式 */
.card {
  background: white;
  border-radius: 10px;
  padding: 1.5rem;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  margin-bottom: 1.5rem;
}

.btn {
  padding: 0.5rem 1.5rem;
  border: none;
  border-radius: 5px;
  cursor: pointer;
  font-size: 1rem;
  transition: all 0.3s ease;
}

.btn-primary {
  background-color: #667eea;
  color: white;
}

.btn-primary:hover {
  background-color: #5568d3;
}

.btn-secondary {
  background-color: #6c757d;
  color: white;
}

.btn-secondary:hover {
  background-color: #5a6268;
}

table {
  width: 100%;
  border-collapse: collapse;
  background: white;
  border-radius: 10px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

thead {
  background-color: #667eea;
  color: white;
}

th, td {
  padding: 1rem;
  text-align: left;
}

tbody tr:hover {
  background-color: #f8f9fa;
}

tbody tr {
  border-bottom: 1px solid #e9ecef;
}

.grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 1.5rem;
}

.loading {
  text-align: center;
  padding: 2rem;
  font-size: 1.2rem;
  color: #667eea;
}

.error {
  background-color: #f8d7da;
  color: #721c24;
  padding: 1rem;
  border-radius: 5px;
  margin-bottom: 1rem;
}

.logout-btn {
  position: fixed;
  top: 20px;
  right: 20px;
  padding: 8px 16px;
  background-color: #ff4757;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.logout-btn:hover {
  background-color: #ff3742;
}
</style>

