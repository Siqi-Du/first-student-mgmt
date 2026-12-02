package com.spring.first_student_mgmt.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity  // specify the class as a jpa entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // @GeneratedValue: specifies generation strategy for PK: auto increment the PK
    private Long id;

    @Column (name = "first_name") // if not add this: default column name is field name:firstName
    private String firstName;

    @Column (name = "last_name")
    private String lastName;

    @Column (name = "email_id", nullable = false, unique = true)
    private String email;

    // 一个学生可以选多门课，同一门课也可以被多个学生选择
    @ManyToMany // Student 和 Course 是多对多关系
    @JoinTable( // 指定用student_courses中间表、哪两列保存选课关系
        name = "student_courses",
        // joinColumns：中间表中指向当前实体 Student 主键的列
        joinColumns = @JoinColumn(name = "student_id"),
        // inverseJoinColumns：中间表中指向另一端 Course 主键的列
        inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private Set<Course> courses = new HashSet<>();
}
