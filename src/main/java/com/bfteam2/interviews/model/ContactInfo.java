package com.bfteam2.interviews.model;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
public class ContactInfo {
    @Field("id")
    private String id;
    private String firstName;
    private String lastName;
    private String cellphone;

}
