package com.bfteam2.interviews.model;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "users")
@Data
public class Employee {
    @Id
    private String id;

    private String firstName;
    private  String email;

    private List<ContactInfo> contacts;
}
