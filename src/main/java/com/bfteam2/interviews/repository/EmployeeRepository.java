package com.bfteam2.interviews.repository;

import com.bfteam2.interviews.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository
        extends MongoRepository<Employee, String> {

    // custom query methods (optional)

    Employee findByEmail(String email);

    List<Employee> findByFirstName(String firstName);
}