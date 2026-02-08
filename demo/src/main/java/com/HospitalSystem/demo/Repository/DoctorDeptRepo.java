package com.HospitalSystem.demo.Repository;

import com.HospitalSystem.demo.Entity.DoctorDepartment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DoctorDeptRepo extends JpaRepository<DoctorDepartment,Long> {
    @Query(value="select d.name from doctors as d left join doctor_department as dd on d.id=dd.doctor_id left join department as dept on dd.department_id=dept.id where dept.name=:name",nativeQuery =true)
    List<String>findByDepartment(@Param("name") String name);
}
