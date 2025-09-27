package com.iplus.studentManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iplus.studentManagement.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
