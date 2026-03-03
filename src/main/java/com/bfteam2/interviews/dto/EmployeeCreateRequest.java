package com.bfteam2.interviews.dto;

import lombok.Data;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Data
public class EmployeeCreateRequest {

    @NotBlank
    @Size(max = 80)
    private String fullName;

    @NotBlank
    @Email
    @Size(max = 120)
    private String email;

    @NotBlank
    @Size(max = 60)
    private String department;

    @NotNull
    private Long departmentId;


}