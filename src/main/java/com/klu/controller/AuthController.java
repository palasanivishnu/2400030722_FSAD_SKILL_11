package com.klu.controller;

import com.klu.model.User;
import com.klu.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // CREATE
    @PostMapping
    public User addCustomer(@RequestBody User customer) {
        return userService.addCustomer(customer);
    }

    // READ ALL
    @GetMapping
    public List<User> getAllCustomers() {
        return userService.getAllCustomers();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public User getCustomerById(@PathVariable Long id) {
        return userService.getCustomerById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public User updateCustomer(@PathVariable Long id, @RequestBody User customer) {
        return userService.updateCustomer(id, customer);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        userService.deleteCustomer(id);
        return "Customer deleted successfully";
    }
}
