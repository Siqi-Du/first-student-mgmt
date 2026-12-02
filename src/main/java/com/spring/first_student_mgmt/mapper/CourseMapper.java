package com.spring.first_student_mgmt.mapper;

import com.spring.first_student_mgmt.dto.CourseDto;
import com.spring.first_student_mgmt.entity.Course;

public class CourseMapper {
    public static CourseDto mapToCourseDto(Course course) {
        return new CourseDto(course.getId(), course.getName());
    }
}
