package com.example.studentmanagement.dto;

import com.example.studentmanagement.entity.Course;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponse {

    private Long id;
    private String courseName;
    private String duration;
    private Double fees;
    private String instructorName;

    public static CourseResponse from(Course course) {
        if (course == null) {
            return null;
        }
        return new CourseResponse(
                course.getId(),
                course.getCourseName(),
                course.getDuration(),
                course.getFees(),
                course.getInstructorName()
        );
    }
}