package ru.gl.ms_cs.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.customer.CustomerDto;
import ru.gl.ms_cs.entity.Customer;
import ru.gl.ms_cs.exception.BadRequestException;
import ru.gl.ms_cs.exception.ConflictException;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.CustomerMapper;
import ru.gl.ms_cs.repository.CustomerRep;
import ru.gl.ms_cs.service.CustomerService;
import ru.gl.ms_cs.service.SecurityService;
import ru.gl.ms_cs.util.StringUtils;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final SecurityService securityService;
    private final CustomerRep customerRep;
    private final CustomerMapper customerMapper;
    private final ServerLogServiceImpl serverLogService;

    public CustomerServiceImpl(
            SecurityService securityService,
            CustomerRep customerRep,
            CustomerMapper customerMapper,
            ServerLogServiceImpl serverLogService) {
        this.securityService = securityService;
        this.customerRep = customerRep;
        this.customerMapper = customerMapper;
        this.serverLogService = serverLogService;
    }

    @Transactional(readOnly = true)
    @Override
    public List<CustomerDto> getCustomers() {
//        securityService.ensureAdmin();

        return customerRep.findAll().stream()
                .sorted(Comparator.comparing(Customer::getId))
                .map(customerMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public CustomerDto getCustomer(Long id) {
//        securityService.ensureAdmin();

        Customer customer = customerRep.findById(id).orElseThrow(() -> new RecordNotFoundException("Клиент не найден"));
        return customerMapper.toDto(customer);
    }

    @Transactional
    @Override
    public Long createCustomer(CustomerDto customer) {
        securityService.ensureAdmin();
        validate(customer);

        if (customerRep.existsByName(customer.getName())) {
            throw new ConflictException("Клиент с таким именем уже существует");
        }

        Customer cust = customerMapper.toEntity(customer);
        cust.setCreated(LocalDateTime.now());
        customerRep.save(cust);
        serverLogService.logCreation(cust);

        return cust.getId();
    }

    @Transactional
    @Override
    public void updateCustomer(CustomerDto customerDto) {
        securityService.ensureAdmin();
        validate(customerDto);

        if (customerRep.existsByNameAndIdNot(customerDto.getName(), customerDto.getId())) {
            throw new ConflictException("Клиент с таким именем уже существует");
        }

        Customer customer = customerRep
                .findById(customerDto.getId())
                .orElseThrow(() -> new RecordNotFoundException("Клиент не найден"));
        Customer customerBeforeChanges = new Customer(customer);

        customer.setActive(customerDto.isActive());
        customer.setName(customerDto.getName());

        customerRep.save(customer);
        serverLogService.logUpdate(customerBeforeChanges, customer);
    }

    @Transactional
    @Override
    public void deleteCustomer(Long customerId) {
        securityService.ensureAdmin();

        Customer customer = customerRep
                .findById(customerId)
                .orElseThrow(() -> new RecordNotFoundException("Клиент не найден"));

        customerRep.delete(customer);
        serverLogService.logDeletion(customer);
    }

    private void validate(CustomerDto customer) {
        if (customer == null || StringUtils.isNullOrEmpty(customer.getName())) {
            throw new BadRequestException("Необходимо указать имя");
        }
    }
}
