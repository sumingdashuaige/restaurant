package com.restaurant.service;

import com.restaurant.entity.Customer;
import com.restaurant.entity.Order;
import com.restaurant.repository.CustomerRepository;
import com.restaurant.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final OrderRepository orderRepository;

    public CustomerService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> getOrdersForCustomer(String customerId) {
        return orderRepository.findByCustomerIdOrderByOrderTimeDesc(customerId);
    }

    @Autowired
    private CustomerRepository customerRepository;

    public Customer findByAccount(String account) {
        // 可以用ID、手机号或邮箱登录
        return customerRepository.findByCustomerIdOrPhoneOrEmail(account, account, account);
    }
}
