import request from './axios'

// ==================== 测试接口 ====================
export const testConnection = () => {
  return request.get('/test')
}

// ==================== 菜品相关 ====================
export const getAllDishes = () => {
  return request.get('/api/dishes')
}

export const getDishById = (dishId) => {
  return request.get(`/api/dishes/${dishId}`)
}

export const createDish = (dish) => {
  return request.post('/api/dishes', dish)
}

export const updateDish = (dishId, dish) => {
  return request.put(`/api/dishes/${dishId}`, dish)
}

export const deleteDish = (dishId) => {
  return request.delete(`/api/dishes/${dishId}`)
}

// ==================== 订单相关 ====================
export const getAllOrders = () => {
  return request.get('/api/orders')
}

export const getOrderById = (orderId) => {
  return request.get(`/api/orders/${orderId}`)
}

export const createOrder = (order) => {
  return request.post('/api/orders', order)
}

export const updateOrder = (orderId, order) => {
  return request.put(`/api/orders/${orderId}`, order)
}

export const deleteOrder = (orderId) => {
  return request.delete(`/api/orders/${orderId}`)
}

// ==================== 餐桌相关 ====================
export const getAllTables = () => {
  return request.get('/api/tables')
}

export const getTableById = (tableId) => {
  return request.get(`/api/tables/${tableId}`)
}

export const createTable = (table) => {
  return request.post('/api/tables', table)
}

export const updateTable = (tableId, table) => {
  return request.put(`/api/tables/${tableId}`, table)
}

export const deleteTable = (tableId) => {
  return request.delete(`/api/tables/${tableId}`)
}

// ==================== 顾客相关 ====================
export const getAllCustomers = () => {
  return request.get('/api/customers')
}

export const getCustomerById = (customerId) => {
  return request.get(`/api/customers/${customerId}`)
}

export const getCustomerOrders = (customerId) => {
  return request.get(`/api/customers/${customerId}/orders`)
}

export const createCustomer = (customer) => {
  return request.post('/api/customers', customer)
}

export const updateCustomer = (customerId, customer) => {
  return request.put(`/api/customers/${customerId}`, customer)
}

export const deleteCustomer = (customerId) => {
  return request.delete(`/api/customers/${customerId}`)
}

// ==================== 员工相关 ====================
export const getAllEmployees = () => {
  return request.get('/api/employees')
}

export const getEmployeeById = (employeeId) => {
  return request.get(`/api/employees/${employeeId}`)
}

export const getEmployeeOrders = (employeeId) => {
  return request.get(`/api/employees/${employeeId}/orders`)
}

export const createEmployee = (employee) => {
  return request.post('/api/employees', employee)
}

export const updateEmployee = (employeeId, employee) => {
  return request.put(`/api/employees/${employeeId}`, employee)
}

export const deleteEmployee = (employeeId) => {
  return request.delete(`/api/employees/${employeeId}`)
}

// ==================== 评论相关 ====================
export const getAllComments = () => {
  return request.get('/api/comments')
}

export const getCommentById = (commentId) => {
  return request.get(`/api/comments/${commentId}`)
}

export const createComment = (comment) => {
  return request.post('/api/comments', comment)
}

export const updateComment = (commentId, comment) => {
  return request.put(`/api/comments/${commentId}`, comment)
}

export const deleteComment = (commentId) => {
  return request.delete(`/api/comments/${commentId}`)
}

