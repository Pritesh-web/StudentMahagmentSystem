package com.example.studentmanagement.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "departments")
@Data
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String departmentName;
    @OneToMany(mappedBy = "department", fetch = FetchType.LAZY)
    private List<Student> students;
}