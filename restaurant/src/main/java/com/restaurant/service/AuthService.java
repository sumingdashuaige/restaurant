package com.restaurant.service;

import com.restaurant.entity.Employee;
import com.restaurant.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    private final EmployeeRepository employeeRepository;

    public AuthService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Optional<Employee> login(String name, String password) {
        Optional<Employee> e = employeeRepository.findByName(name);
        if (e.isPresent() && e.get().getPassword() != null && e.get().getPassword().equals(password)) {
            return e;
        }
        return Optional.empty();
    }
}
