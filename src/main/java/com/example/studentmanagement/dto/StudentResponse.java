package com.example.studentmanagement.dto;

import com.example.studentmanagement.entity.Student;

import java.time.LocalDate;

public record StudentResponse(

        Long id,
        String firstName,
        String lastName,
        String email,
        String phone,
        String course,
        LocalDate dateOfBirth,
        AddressResponse address

) {

    public static StudentResponse from(Student student) {

        return new StudentResponse(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getPhone(),
                student.getCourse(),
                student.getDateOfBirth(),
                AddressResponse.from(student.getAddress())
        );
    }
}