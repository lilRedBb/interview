package com.bfteam2.interviews.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EmployeeResponse {
    private Long id;
    private String fullName;
    private String email;
    private String department;
    private LocalDate createdAt;
}
