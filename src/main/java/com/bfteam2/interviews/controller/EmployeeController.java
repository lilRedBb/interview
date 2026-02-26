package com.bfteam2.interviews.controller;


import com.bfteam2.interviews.model.EmployeeSql;
import com.bfteam2.interviews.serivce.EmployeeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/{userId}")
    public EmployeeSummaryResponse getByUserId(@PathVariable String userId) {
        EmployeeSql profile = employeeService.getByUserId(userId);

        //return employeeProfileMapper.toResponse(profile);
        return employeeSummaryMapper.toResponse(profile);
    }
}
