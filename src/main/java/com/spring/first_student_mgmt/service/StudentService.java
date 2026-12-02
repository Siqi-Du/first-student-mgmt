package com.spring.first_student_mgmt.service;

import java.util.List;

import com.spring.first_student_mgmt.dto.StudentDto;
import com.spring.first_student_mgmt.dto.CourseDto;

public interface StudentService {
    StudentDto createStudent(StudentDto studentDto);

    StudentDto getStudentById(Long studentId);

    List<StudentDto> getAllStudents();

    List<StudentDto> getStudentsByLastName(String lastName);

    StudentDto updateStudent(Long studentId, StudentDto updatedStudentDto);

    void deleteStudent(Long studentId);

    void enrollCourse(Long studentId, Long courseId);

    List<CourseDto> getStudentCourses(Long studentId);

    void dropCourse(Long studentId, Long courseId);
}
