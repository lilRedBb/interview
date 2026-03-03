package com.bfteam2.interviews.repository;

import com.bfteam2.interviews.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findEmployeeByEmail(String email);

    boolean existsByEmailIgnoreCase(String email);

    List<Employee> findEmployeesByDepartmentIgnoreCaseOrderByFullNameAsc(String department);

    Page<Employee> findByDepartmentIgnoreCase(String department, Pageable pageable);

    // custom JPQL query  blur search the email and fullname that has the key
    @Query("select e from Employee e where lower(e.fullName) like lower(concat('%', :keyword, '%'))or lower(e.email) like lower(concat('%', :keyword, '%'))")
    Page<Employee> search(@Param("keyword") String keyword, Pageable pageable);
}
