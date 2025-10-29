package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.customer.CustomerDto;

import java.util.List;

public interface CustomerService {

    List<CustomerDto> getCustomers();

    CustomerDto getCustomer(Long id);

    Long createCustomer(CustomerDto Customer);

    void updateCustomer(CustomerDto Customer);

    void deleteCustomer(Long customerId);
}
