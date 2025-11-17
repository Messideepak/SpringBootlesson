package com.deepak.kiddo.service;

import com.deepak.kiddo.dto.RequestCustomers;
import com.deepak.kiddo.entity.Customers;
import com.deepak.kiddo.repo.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomersService {
    @Autowired
    private CustomerRepo customerRepo;
    public Customers saveCustomers(RequestCustomers requestCustomers) {
        Customers customers = new Customers();
        customers.setId(customers.getId());
        customers.setEmail(customers.getEmail());
        customers.setPassword(customers.getPassword());
        customers.setFullName(customers.getFullName());
        return customerRepo.save(customers);
    }
}
