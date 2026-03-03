package com.bfteam2.interviews.webPrac;

import lombok.*;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String projectName;

    // Inverse side
    @ManyToMany(mappedBy = "projects")
    private Set<Employee> employees = new HashSet<>();
}
