package com.HospitalSystem.demo.Repository;

import com.HospitalSystem.demo.Entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepo extends JpaRepository<Department,Long> {
}
