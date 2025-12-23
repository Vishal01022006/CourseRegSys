package com.example.CourseRegSys.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Course {
    @Id
    private int CourseId;
    private String CourseName;
    private String CourseDesc;
    private String CourseTutor;
}
