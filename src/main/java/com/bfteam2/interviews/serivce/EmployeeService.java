package com.bfteam2.interviews.serivce;

import com.bfteam2.interviews.model.Employee;
import com.bfteam2.interviews.model.EmployeeSql;
import com.bfteam2.interviews.repository.EmployeeRepositorySql;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeRepositorySql repo;

    public EmployeeService(EmployeeRepositorySql repo) {
        this.repo = repo;
    }

    public EmployeeSql getByUserId(String userId) {
        return repo.findById(userId)
                .orElseThrow(() -> new RuntimeException("EmployeeProfile not found for user_id: " + userId));
    }
}