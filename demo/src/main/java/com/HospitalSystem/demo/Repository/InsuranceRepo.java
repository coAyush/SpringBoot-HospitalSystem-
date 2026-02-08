package com.HospitalSystem.demo.Repository;

import com.HospitalSystem.demo.Entity.Insurance;
import com.HospitalSystem.demo.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface InsuranceRepo extends JpaRepository<Insurance,Integer> {
    @Query(value="select i.* from insurance as i left join patients as p on i.id=p.insurance_id where p.name=:name",nativeQuery=true)
    List<Insurance> findByPatientName(@Param("name") String name);
}
