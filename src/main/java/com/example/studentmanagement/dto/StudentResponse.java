package com.example.studentmanagement.dto;

import com.example.studentmanagement.entity.Student;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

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
    private LocalDate dateOfBirth;
    private AddressResponse address;
    private String departmentName;
    private List<CourseResponse> courses;

    public static StudentResponse from(Student student) {
        if (student == null) {
            return null;
        }

        return new StudentResponse(student.getId(), student.getFirstName(), student.getLastName(), student.getEmail(), student.getPhone(), student.getDateOfBirth(), AddressResponse.from(student.getAddress()), student.getDepartment() != null ? student.getDepartment().getDepartmentName() : null, student.getCourses() != null ? student.getCourses().stream().map(CourseResponse::from).toList() : null);
    }
}