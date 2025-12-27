package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Customer;
import com.examly.springapp.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        Customer saved = customerService.addCustomer(customer);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        Customer customer = customerService.getCustomerById(id);
        if (customer == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(customer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id,
                                                   @RequestBody Customer customer) {
        Customer updated = customerService.updateCustomer(id, customer);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
customerService.deleteCustomer(id);
return ResponseEntity.noContent().build();
}

@GetMapping("/page/{page}/{size}")
public ResponseEntity<Page<Customer>> getCustomersPage(@PathVariable int page,
@PathVariable int size) {
Page<Customer> result = customerService.getCustomersPage(page, size);
return ResponseEntity.ok(result);
}

@GetMapping("/email/{email}")
public ResponseEntity<?> getCustomerByEmail(@PathVariable String email) {
Customer customer = customerService.getCustomerByEmail(email);
if (customer == null) {
String msg = "Customer not found with email: " + email;
return ResponseEntity.status(HttpStatus.NOT_FOUND).body(msg);
}
return ResponseEntity.ok(customer);
}

@GetMapping("/creditScore/{score}")
public ResponseEntity<?> getCustomersByCreditScore(@PathVariable Double score) {
List<Customer> customers = customerService.getCustomersByCreditScoreGreaterThanEqual(score);
if (customers == null || customers.isEmpty()) {
String msg = "No customers found with credit score >= " + score;
return ResponseEntity.status(HttpStatus.NOT_FOUND).body(msg);
}
return ResponseEntity.ok(customers);
}
}