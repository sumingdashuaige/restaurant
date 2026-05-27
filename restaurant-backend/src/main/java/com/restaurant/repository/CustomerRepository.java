package com.restaurant.repository;

import com.restaurant.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, String> {
    Customer findByCustomerIdOrPhoneOrEmail(String customerId, String phone, String email);
}

