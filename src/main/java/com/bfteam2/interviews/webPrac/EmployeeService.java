package com.bfteam2.interviews.webPrac;

import com.bfteam2.interviews.dto.EmployeeCreateRequest;
import com.bfteam2.interviews.model.Department;
import com.bfteam2.interviews.model.Employee;
import com.bfteam2.interviews.repository.DepartmentRepository;
import com.bfteam2.interviews.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import javax.validation.constraints.Size;

@Service
public class EmployeeService {
    private EmployeeRepository repo;
    private DepartmentRepository deRepo;


    public EmployeeService(EmployeeRepository repo, DepartmentRepository deRepo) {
        this.repo = repo;
        this.deRepo = deRepo;
    }

    public Employee getById(Long id){

        return repo.findById(id).orElseThrow(()->new RuntimeException("employee with id "+id+" not found"));
    }

    @Transactional
    public Employee create(EmployeeCreateRequest req){
        if (repo.existsByEmailIgnoreCase(req.getEmail())){
            throw new RuntimeException("email already used");
        }
        Department department = deRepo.findById(req.getDepartmentId()).orElseThrow(()->new RuntimeException("department not found"));

        Employee saved = new Employee();
        saved.setEmail(req.getEmail());
        saved.setFullName(req.getFullName());
        saved.setDepartment(department);
        return repo.save(saved);
    }
}
