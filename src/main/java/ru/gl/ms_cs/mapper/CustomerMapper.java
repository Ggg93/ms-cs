package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.customer.CustomerDto;
import ru.gl.ms_cs.entity.Customer;

@Component
public class CustomerMapper {

    public CustomerDto toDto(Customer cust) {
        return new CustomerDto(
                cust.getId(),
                cust.getName(),
                cust.getActive(),
                cust.getCreated());
    }

    public Customer toEntity(CustomerDto cust) {
        return new Customer(
                cust.getId(),
                cust.getName(),
                cust.isActive(),
                cust.getCreated());
    }

}
