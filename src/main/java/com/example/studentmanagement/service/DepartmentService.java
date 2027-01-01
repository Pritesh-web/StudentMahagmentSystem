package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.DepartmentRequest;
import com.example.studentmanagement.dto.DepartmentResponse;

import java.util.List;

public interface DepartmentService {

    DepartmentResponse createDepartment(DepartmentRequest departmentRequest);

    List<DepartmentResponse> getAllDepartment();

    DepartmentResponse getDepartmentById(Long id);
}