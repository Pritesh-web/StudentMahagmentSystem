package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.AddressRequest;
import com.example.studentmanagement.dto.StudentRequest;
import com.example.studentmanagement.dto.StudentResponse;
import com.example.studentmanagement.entity.Address;
import com.example.studentmanagement.entity.Course;
import com.example.studentmanagement.entity.Department;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.exception.DuplicateEmailException;
import com.example.studentmanagement.exception.ResourceNotFoundException;
import com.example.studentmanagement.repository.CourseRepository;
import com.example.studentmanagement.repository.DepartmentRepository;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;
    private final CourseRepository courseRepository;

    public StudentServiceImpl(StudentRepository studentRepository, DepartmentRepository departmentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public StudentResponse createStudent(StudentRequest request) {

        String email = request.getEmail().trim().toLowerCase();
        if (studentRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateEmailException("Email already registered: " + email);
        }

        Department department = findDepartment(request.getDepartmentId());
        List<Course> courses = resolveCourses(request.getCourseId());
        Student student = new Student();
        student.setFirstName(request.getFirstName().trim());
        student.setLastName(request.getLastName().trim());
        student.setEmail(email);
        student.setPhone(request.getPhone());
        student.setCourses(courses);
        student.setDateOfBirth(request.getDateOfBirth());
        student.setDepartment(department);

        if (request.getAddress() != null) {
            student.setAddress(mapAddress(request.getAddress()));
        }

        Student savedStudent = studentRepository.save(student);
        return StudentResponse.from(savedStudent);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll().stream().map(StudentResponse::from).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getStudentById(Long id) {
        Student student = findStudent(id);
        return StudentResponse.from(student);
    }

    @Override
    public StudentResponse updateStudent(Long id, StudentRequest request) {

        Student student = findStudent(id);

        String email = request.getEmail().trim().toLowerCase();

        studentRepository.findByEmailIgnoreCase(email).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new DuplicateEmailException("Email already registered: " + email);
            }
        });

        student.setFirstName(request.getFirstName().trim());
        student.setLastName(request.getLastName().trim());
        student.setEmail(email);
        student.setPhone(request.getPhone());
        student.setDateOfBirth(request.getDateOfBirth());

        if (request.getAddress() != null) {
            if (student.getAddress() == null) {
                student.setAddress(mapAddress(request.getAddress()));
            } else {
                updateAddress(student.getAddress(), request.getAddress());
            }
        } else {
            student.setAddress(null);
        }

        Department department = findDepartment(request.getDepartmentId());
        student.setDepartment(department);
        List<Course> newCourses = resolveCourses(request.getCourseId());
        student.getCourses().clear();
        student.getCourses().addAll(newCourses);

        Student updatedStudent = studentRepository.save(student);
        return StudentResponse.from(updatedStudent);
    }

    @Override
    public void deleteStudent(Long id) {
        Student student = findStudent(id);
        student.getCourses().clear();
        studentRepository.save(student);
        studentRepository.delete(student);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getByEmail(String email) {
        String normalizedEmail = email.trim().toLowerCase();
        Student student = studentRepository.findByEmail(normalizedEmail).orElseThrow(() -> new ResourceNotFoundException("Student not found with email: " + normalizedEmail));
        return StudentResponse.from(student);
    }

    private Student findStudent(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    private Department findDepartment(Long departmentId) {
        if (departmentId == null) {
            throw new ResourceNotFoundException("Department id must not be null");
        }
        return departmentRepository.findById(departmentId).orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + departmentId));
    }

    private List<Course> resolveCourses(List<Long> courseIds) {
        if (courseIds == null || courseIds.isEmpty()) {
            return new ArrayList<>();
        }

        Set<Long> uniqueIds = new HashSet<>(courseIds);
        List<Course> found = courseRepository.findAllById(uniqueIds);

        if (found.size() != uniqueIds.size()) {
            Set<Long> foundIds = found.stream().map(Course::getId).collect(Collectors.toSet());
            List<Long> missing = uniqueIds.stream().filter(cid -> !foundIds.contains(cid)).toList();
            throw new ResourceNotFoundException("Course(s) not found with id(s): " + missing);
        }

        return new ArrayList<>(found);
    }

    private Address mapAddress(AddressRequest request) {
        Address address = new Address();
        address.setCity(request.getCity().trim());
        address.setState(request.getState().trim());
        address.setCountry(request.getCountry().trim());
        return address;
    }

    private void updateAddress(Address address, AddressRequest request) {
        address.setCity(request.getCity().trim());
        address.setState(request.getState().trim());
        address.setCountry(request.getCountry().trim());
    }
}