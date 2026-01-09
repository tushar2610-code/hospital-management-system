package com.Pukaar.hospitalManagement.repository;

import com.Pukaar.hospitalManagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}