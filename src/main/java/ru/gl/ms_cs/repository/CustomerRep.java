package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.Customer;

public interface CustomerRep extends JpaRepository<Customer, Long> {

    boolean existsByName(String name);

    boolean existsByNameAndIdNot(String name, Long id);
}
