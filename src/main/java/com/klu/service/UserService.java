package com.klu.service;

import com.klu.model.User;
import com.klu.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final CustomerRepository customerRepository;

    public UserService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // CREATE
    public User addCustomer(User customer) {
        return customerRepository.save(customer);
    }

    // READ ALL
    public List<User> getAllCustomers() {
        return customerRepository.findAll();
    }

    // READ BY ID
    public User getCustomerById(Long id) {
        return customerRepository.findById(id).orElse(null);
    }

    // UPDATE
    public User updateCustomer(Long id, User customer) {
        User existing = customerRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(customer.getName());
            existing.setEmail(customer.getEmail());
            return customerRepository.save(existing);
        }
        return null;
    }

    // DELETE
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }
}
