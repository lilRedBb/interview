package com.bfteam2.interviews.model;


import lombok.Data;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "employees")
@Data
public class EmployeeSql {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String email;

    @OneToMany(
            mappedBy = "employee",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<ContactInfoSql> contacts;


}