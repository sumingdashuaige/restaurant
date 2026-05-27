package com.restaurant.controller;

import com.restaurant.entity.Employee;
import com.restaurant.entity.Order;
import com.restaurant.repository.EmployeeRepository;
import com.restaurant.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private EmployeeService employeeService;

    // 获取所有员工
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // 根据ID获取员工
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable String id) {
        return employeeRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 获取员工处理的订单
    @GetMapping("/{employeeId}/orders")
    public ResponseEntity<List<Order>> getOrders(@PathVariable String employeeId) {
        List<Order> orders = employeeService.getOrdersForEmployee(employeeId);
        return ResponseEntity.ok(orders);
    }

    // 创建新员工
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    // 更新员工
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable String id, @RequestBody Employee employeeDetails) {
        return employeeRepository.findById(id)
                .map(employee -> {
                    employee.setName(employeeDetails.getName());
                    employee.setRole(employeeDetails.getRole());
                    employee.setGender(employeeDetails.getGender());
                    employee.setAge(employeeDetails.getAge());
                    if (employeeDetails.getPassword() != null && !employeeDetails.getPassword().isEmpty()) {
                        employee.setPassword(employeeDetails.getPassword());
                    }
                    return ResponseEntity.ok(employeeRepository.save(employee));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 删除员工
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable String id) {
        return employeeRepository.findById(id)
                .map(employee -> {
                    employeeRepository.delete(employee);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}

