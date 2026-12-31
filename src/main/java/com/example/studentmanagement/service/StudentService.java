package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.AddressRequest;
import com.example.studentmanagement.dto.StudentRequest;
import com.example.studentmanagement.dto.StudentResponse;
import com.example.studentmanagement.entity.Address;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.exception.DuplicateEmailException;
import com.example.studentmanagement.exception.ResourceNotFoundException;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // CREATE STUDENT

    public StudentResponse createStudent(StudentRequest request) {

        if (studentRepository.existsByEmailIgnoreCase(request.email().trim())) {
            throw new DuplicateEmailException("Email already registered: " + request.email());
        }

        Student student = new Student();
        request.firstName().trim();
        request.lastName().trim();
        request.email().trim().toLowerCase();
        request.phone();
        request.course();
        request.dateOfBirth();

        // Set address

        if (request.address() != null) {
            student.setAddress(mapAddress(request.address()));
        }

        Student savedStudent = studentRepository.save(student);

        return StudentResponse.from(savedStudent);
    }

    // GET ALL STUDENTS

    @Transactional(readOnly = true)
    public List<StudentResponse> getAllStudents() {

        return studentRepository.findAll().stream().map(StudentResponse::from).toList();
    }

    // GET STUDENT BY ID

    @Transactional(readOnly = true)
    public StudentResponse getStudentById(Long id) {

        Student student = findStudent(id);

        return StudentResponse.from(student);
    }

    // UPDATE STUDENT

    public StudentResponse updateStudent(Long id, StudentRequest request) {

        Student student = findStudent(id);

        // Check duplicate email

        studentRepository.findByEmailIgnoreCase(request.email().trim()).ifPresent(existing -> {

            if (!existing.getId().equals(id)) {

                throw new DuplicateEmailException("Email already registered: " + request.email());
            }
        });

        // Update student details

        student.setFirstName(request.firstName().trim());
        student.setLastName(request.lastName().trim());
        student.setEmail(request.email().trim().toLowerCase());
        student.setPhone(request.phone());
        student.setCourse(request.course());
        student.setDateOfBirth(request.dateOfBirth());

        // Update address

        if (request.address() != null) {

            if (student.getAddress() == null) {

                // Create new address

                student.setAddress(mapAddress(request.address()));

            } else {

                // Update existing address

                updateAddress(student.getAddress(), request.address());
            }

        } else {

            // Remove existing address

            student.setAddress(null);
        }

        Student updatedStudent = studentRepository.save(student);

        return StudentResponse.from(updatedStudent);
    }

    // DELETE STUDENT

    public void deleteStudent(Long id) {

        Student student = findStudent(id);

        studentRepository.delete(student);
    }

    // FIND STUDENT

    private Student findStudent(Long id) {

        return studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    // MAP ADDRESS REQUEST TO ENTITY

    private Address mapAddress(AddressRequest request) {

        Address address = new Address();

        address.setCity(request.city().trim());
        address.setState(request.state().trim());
        address.setCountry(request.country().trim());

        return address;
    }

    // UPDATE ADDRESS

    private void updateAddress(Address address, AddressRequest request) {

        address.setCity(request.city().trim());
        address.setState(request.state().trim());
        address.setCountry(request.country().trim());
    }
}