package com.spring.first_student_mgmt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.first_student_mgmt.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
