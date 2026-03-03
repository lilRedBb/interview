package com.bfteam2.interviews.serivce;


import com.bfteam2.interviews.dto.EmployeeCreateRequest;
import com.bfteam2.interviews.model.Department;
import com.bfteam2.interviews.model.Employee;
import com.bfteam2.interviews.repository.DepartmentRepository;
import com.bfteam2.interviews.repository.EmployeeRepository;
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Service
public class EmployeeService {
    private EmployeeRepository repo;
    private DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository repo, DepartmentRepository departmentRepository){
        this.repo = repo;
        this.departmentRepository = departmentRepository;

    }

    public Employee getById(Long id){
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Employee not found: " + id));
    }

    @Transactional
    public Employee create(EmployeeCreateRequest req){
        if (repo.existsByEmailIgnoreCase(req.getEmail())){
            throw new RuntimeException("Email already exits " + req.getEmail());
        }
        Department department = departmentRepository.findById(req.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        Employee employee = new Employee();
        employee.setFullName(req.getFullName());
        employee.setEmail(req.getEmail());
        employee.setDepartment(department);
        return repo.save(employee);
    }

    @Transactional
    public Employee changeDepartment(Long id, String newDepartment) {
        Employee e = getById(id);
        e.setDepartment(newDepartment.trim());
        return repo.save(e);
    }

    public Page<Employee> list(String department, String keyword, int page, int size){
        Pageable pageable = PageRequest.of(page, size, Sort.by("fullName").ascending());

        if (keyword!=null && !keyword.isEmpty()){
            return repo.search(keyword.trim(), pageable);
        }
        if (department!=null && !department.isEmpty()){
            return repo.findByDepartmentIgnoreCase(department, pageable);
        }
        return repo.findAll(pageable);

    }


}
