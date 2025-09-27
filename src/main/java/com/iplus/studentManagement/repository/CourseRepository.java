package com.iplus.studentManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iplus.studentManagement.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long>  {

}
