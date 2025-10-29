package ru.gl.ms_cs.controller.customer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gl.ms_cs.dto.customer.CustomerDto;
import ru.gl.ms_cs.service.CustomerService;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private static final Logger log = LoggerFactory.getLogger(CustomerController.class);
    private final CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/getCustomers")
    public ResponseEntity<?> getCustomers() {
        log.info("getCustomers");
        List<CustomerDto> customers = customerService.getCustomers();
        return ResponseEntity.ok(customers);
    }

    @GetMapping("/getCustomer/{id}")
    public ResponseEntity<?> getCustomer(@PathVariable Long id) {
        log.info("getCustomer: id={}", id);
        CustomerDto customer = customerService.getCustomer(id);
        return ResponseEntity.ok(customer);
    }

    @PostMapping("/createCustomer")
    public ResponseEntity<?> createCustomer(@RequestBody CustomerDto customer) {
        log.info("createCustomer: name={}", customer.getName());
        Long id = customerService.createCustomer(customer);
        return ResponseEntity.ok(id);
    }

    @PutMapping("/updateCustomer")
    public ResponseEntity<?> updateCustomer(@RequestBody CustomerDto customer) {
        log.info("updateCustomer: name={}", customer.getName());
        customerService.updateCustomer(customer);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/deleteCustomer/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long id) {
        log.info("deleteCustomer: id={}", id);
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
}
