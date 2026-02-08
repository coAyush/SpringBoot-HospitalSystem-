package com.HospitalSystem.demo.Repository;

import com.HospitalSystem.demo.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PatientRepo extends JpaRepository<Patient,Long> {

    @Query(value="select p.* from patients as p where p.insurance_id is not null",nativeQuery = true)
        List<Patient>findInsurancsIssued();

}
