package com.bfteam2.interviews.model;


import lombok.Data;

import javax.persistence.*;

@Entity
@Table(name = "contact_info")
@Data
public class ContactInfoSql {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;
    private String firstName;
    private String lastName;
    private String cellphone;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private EmployeeSql employeeSql;
}
