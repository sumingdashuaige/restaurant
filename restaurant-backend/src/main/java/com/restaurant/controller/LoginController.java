package com.restaurant.controller;

import com.restaurant.entity.Customer;
import com.restaurant.entity.Employee;
import com.restaurant.service.CustomerService;
import com.restaurant.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/login")
@CrossOrigin(origins = "http://localhost:5173")
public class LoginController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private EmployeeService employeeService;

    // 登录接口
    @PostMapping
    public ResponseEntity<?> login(@RequestParam String account,
                                   @RequestParam String password,
                                   @RequestParam String type) {
        if ("customer".equalsIgnoreCase(type)) {
            Customer customer = customerService.findByAccount(account);
            if (customer != null && customer.getPassword().equals(password)) {
                return ResponseEntity.ok(Map.of("success", true, "role", "customer"));
            }
            return ResponseEntity.status(401).body(Map.of("success", false, "message", "invalid_customer"));

        } else if ("employee".equalsIgnoreCase(type)) {
            Employee employee = employeeService.findById(account);

            System.out.println(">>> 收到账号：" + account);
            System.out.println(">>> 查询结果：" + employee);
            if (employee != null) {
                System.out.println(">>> 数据库密码：" + employee.getPassword());
                System.out.println(">>> 输入密码：" + password);
            }

            if (employee != null && employee.getPassword().equals(password)) {

                System.out.println(">>> 登录成功");

                return ResponseEntity.ok(Map.of("success", true, "role", "employee"));
            }

            System.out.println(">>> 登录失败");

            return ResponseEntity.status(401).body(Map.of("success", false, "message", "invalid_employee"));
        }
        return ResponseEntity.badRequest().body(Map.of("success", false, "message", "invalid_type"));
    }

}
