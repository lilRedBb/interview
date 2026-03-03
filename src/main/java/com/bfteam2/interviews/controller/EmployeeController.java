package com.bfteam2.interviews.controller;

import com.bfteam2.interviews.dto.EmployeeCreateRequest;
import com.bfteam2.interviews.dto.EmployeeResponse;
import com.bfteam2.interviews.model.Employee;
import com.bfteam2.interviews.serivce.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@RestController
@RequestMapping("/api/employees")
@Validated
public class EmployeeController {
    private final EmployeeService service;


    public EmployeeController(EmployeeService service) {
        this.service = service;
    }


    @PostMapping
    public EmployeeResponse create(@Valid @RequestBody EmployeeCreateRequest req){
        Employee saved = service.create(req);
        return toResponse(saved);
    }

    public EmployeeResponse getById(@PathVariable @Min(1) Long id){
        return toResponse(service.getById(id));
    }

    // GET /api/employees?department=IT&q=john&page=0&size=10
    @GetMapping
    public Page<EmployeeResponse> list(
            @RequestParam(required = false) @Size(max = 60) String department,
            @RequestParam(required = false) @Size(max = 120) String q,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size
    ) {
        return service.list(department, q, page, size).map(this::toResponse);
    }


    // PATCH /api/employees/{id}/department?value=HR
    @PatchMapping("/{id}/department")
    public EmployeeResponse changeDepartment(
            @PathVariable @Min(1) Long id,
            @RequestParam("value") @NotBlank @Size(max = 60) String newDepartment
    ) {
        return toResponse(service.changeDepartment(id, newDepartment));
    }

    private EmployeeResponse toResponse(Employee e) {
        EmployeeResponse response = new EmployeeResponse();
        response.setId(e.getId());
        response.setFullName(e.getFullName());
        response.setEmail(e.getEmail());
        response.setDepartment(e.getDepartment());
        response.setCreatedAt(e.getCreatedAt());
       return response;
    }
}
