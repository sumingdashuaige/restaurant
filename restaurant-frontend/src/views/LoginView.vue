<template>
  <div class="login-container">
    <h2>系统登录</h2>
    <form @submit.prevent="handleLogin">
      <input v-model="account" placeholder="账号（顾客ID/手机号/邮箱；员工ID）" required />
      <input v-model="password" type="password" placeholder="密码" required />

      <select v-model="type" required>
        <option value="customer">顾客</option>
        <option value="employee">员工</option>
      </select>

      <button type="submit">登录</button>
      <p v-if="errorMessage" class="error">{{ errorMessage }}</p>
    </form>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'

const router = useRouter()
const account = ref('')
const password = ref('')
const type = ref('customer') // 默认顾客登录
const errorMessage = ref('')

const handleLogin = async () => {
  errorMessage.value = ''
  try {
    const params = new URLSearchParams()
    params.append('account', account.value)
    params.append('password', password.value)
    params.append('type', type.value)

    const res = await axios.post('http://localhost:8080/api/login', params)

    

    if (res.data.success) {
      // ✅ 登录成功时，保存 token 和 role 到 localStorage
      localStorage.setItem('token', res.data.token)
      localStorage.setItem('role', res.data.role)

      // ✅ 每次登录前先清空旧角色类名，防止切换角色时残留
      document.body.classList.remove('role-employee', 'role-customer')
      // ✅ 根据角色添加新类名
      document.body.classList.add(`role-${res.data.role}`)

      alert('登录成功！')
      router.push('/home') // ✅ 跳转首页
    } else {
      alert('登录失败：' + res.data.message)
    }
  } catch (err) {
    console.error(err)
    alert('登录请求出错')
  

  }


  

}
</script>

<style scoped>
.login-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100vh;
  background: #f5f6fa;
}
form {
  display: flex;
  flex-direction: column;
  gap: 10px;
  width: 260px;
  padding: 20px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 0 10px rgba(0,0,0,0.1);
}
input, select {
  padding: 8px;
  border: 1px solid #ccc;
  border-radius: 4px;
}
button {
  background-color: #42b983;
  color: white;
  border: none;
  padding: 10px;
  cursor: pointer;
  border-radius: 4px;
}
button:hover {
  background-color: #36a174;
}
.error {
  color: red;
  font-size: 14px;
  text-align: center;
}


</style>
