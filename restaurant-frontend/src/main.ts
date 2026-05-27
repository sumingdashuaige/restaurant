import './assets/main.css'

import { createApp } from 'vue'
import { createPinia } from 'pinia'

import App from './App.vue'
import router from './router'

const app = createApp(App)

app.use(createPinia())
app.use(router)


// ✅ 在加载时，根据 localStorage 中的 role 给 body 添加类名
const role = localStorage.getItem('role')
if (role === 'employee') {
  document.body.classList.add('role-employee')
} else if (role === 'customer') {
  document.body.classList.add('role-customer')
}

// 🧩 应用启动时恢复身份类名
const savedRole = localStorage.getItem('role')
if (savedRole === 'employee') {
  document.body.classList.add('role-employee')
} else if (savedRole === 'customer') {
  document.body.classList.add('role-customer')
}


app.mount('#app')
