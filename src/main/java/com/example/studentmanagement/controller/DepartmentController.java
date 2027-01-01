package com.example.studentmanagement.controller;

import com.example.studentmanagement.dto.DepartmentRequest;
import com.example.studentmanagement.dto.DepartmentResponse;
import com.example.studentmanagement.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    public ResponseEntity<DepartmentResponse> createDepartment(@Valid @RequestBody DepartmentRequest departmentRequest) {

        DepartmentResponse departmentResponse = departmentService.createDepartment(departmentRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(departmentResponse);
    }

    @GetMapping
    public ResponseEntity<List<DepartmentResponse>> getAllDepartment() {
        List<DepartmentResponse> getAllDepartment = departmentService.getAllDepartment();
        return ResponseEntity.status(HttpStatus.OK).body(getAllDepartment);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponse> getDepartmentById(@PathVariable Long id) {
        DepartmentResponse response = departmentService.getDepartmentById(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}