package com.vistula.crud.repository;

import com.vistula.crud.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // Spring creates the SQL query from the method name.
    // It searches the text in first name OR last name, case does not matter.
    List<Customer> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);
}
