package com.restaurant.service;

import com.restaurant.entity.Employee;
import com.restaurant.entity.Order;
import com.restaurant.repository.EmployeeRepository;
import com.restaurant.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private OrderRepository orderRepository;

    /**
     * 获取所有员工
     */
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    /**
     * 根据ID获取员工信息
     */
    public Optional<Employee> getEmployeeById(String employeeId) {
        return employeeRepository.findById(employeeId);
    }

    /**
     * 新增或更新员工信息
     */
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    /**
     * 删除员工
     */
    public void deleteEmployee(String employeeId) {
        employeeRepository.deleteById(employeeId);
    }

    /**
     * 根据用户名和密码验证登录
     */



    /** 获取指定员工处理的订单   */
    public List<Order> getOrdersForEmployee(String employeeId) {
        return orderRepository.findByEmployeeId(employeeId);
    }


    /**            */
    public Employee findById(String id) {
        return employeeRepository.findById(id).orElse(null);
    }
}
