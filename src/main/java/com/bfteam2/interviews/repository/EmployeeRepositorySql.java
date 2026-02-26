package com.bfteam2.interviews.repository;

import com.bfteam2.interviews.model.EmployeeSql;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepositorySql
        extends JpaRepository<EmployeeSql, Long> {

    EmployeeSql findByEmail(String email);

    Optional<EmployeeSql> findById(String id);
}
