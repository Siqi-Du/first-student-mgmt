package com.spring.first_student_mgmt.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.first_student_mgmt.dto.CourseDto;
import com.spring.first_student_mgmt.entity.Course;
import com.spring.first_student_mgmt.mapper.CourseMapper;
import com.spring.first_student_mgmt.repository.CourseRepository;
import com.spring.first_student_mgmt.service.CourseService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;

    @Override
    @Transactional
    public CourseDto createCourse(CourseDto courseDto) {
        // 创建时让数据库生成 id，不使用请求中传入的 id。
        Course course = new Course();
        course.setName(courseDto.getName());
        Course savedCourse = courseRepository.save(course);
        return CourseMapper.mapToCourseDto(savedCourse);
    }
}
