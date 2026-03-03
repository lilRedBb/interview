package com.bfteam2.interviews.webPrac;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter@Setter
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false,unique = true)
    private String name;

    // Inverse side
    @OneToMany(mappedBy = "department",
            cascade = CascadeType.ALL)
    private List<Employee> employees = new ArrayList<>();
}
