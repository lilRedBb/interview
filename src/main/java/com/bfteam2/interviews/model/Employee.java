package com.bfteam2.interviews.model;

import lombok.Getter;
import lombok.Setter;
import org.omg.CORBA.PRIVATE_MEMBER;

import javax.persistence.*;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter@Setter
@Table(name = "employees",
indexes = {@Index(name = "idx_employee_email",columnList = "email", unique = true)})
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Email
    @Size(max = 120)
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank
    @Column(nullable = false, length = 80)
    private String fullName;

    @Column(nullable = false, updatable = false)
    private LocalDate cratedAt;

    @OneToOne(mappedBy = "employee",
    cascade = CascadeType.ALL,
    orphanRemoval = true,
    fetch =  FetchType.LAZY)
    private EmployeeProfile profile;

    @ManyToMany
    @JoinTable(name = "employee_project",
            joinColumns = @JoinColumn(name = "employee_id"),
    inverseJoinColumns = @JoinColumn(name = "project_id"))
    private Set<Project> projects = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @PrePersist
    void onCreate(){
        this.cratedAt = LocalDate.now();
    }


    @Version
    private Long version;
}
