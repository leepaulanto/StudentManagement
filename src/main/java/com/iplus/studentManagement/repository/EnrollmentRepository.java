package com.iplus.studentManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iplus.studentManagement.entity.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

}
