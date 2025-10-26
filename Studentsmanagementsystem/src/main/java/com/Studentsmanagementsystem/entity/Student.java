package com.Studentsmanagementsystem.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "students")
@Data // generates getters, setters, toString, equals, and hashCode
@NoArgsConstructor // generates a no-argument constructor
@AllArgsConstructor // generates an all-argument constructor
public class Student {

    @Id
    private String id;
    private String name;
    private String email;
    private String course;
    private int age;
}
