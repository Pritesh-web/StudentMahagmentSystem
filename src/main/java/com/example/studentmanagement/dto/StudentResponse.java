package com.example.studentmanagement.dto;

import com.example.studentmanagement.entity.Student;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String course;
    private LocalDate dateOfBirth;
    private AddressResponse address;
    private String departmentName;

    public static StudentResponse from(Student student) {
        if (student == null) {
            return null;
        }

        return new StudentResponse(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getPhone(),
                student.getCourse(),
                student.getDateOfBirth(),
                AddressResponse.from(student.getAddress()),
                student.getDepartment() != null
                        ? student.getDepartment().getDepartmentName()
                        : null
        );
    }
}