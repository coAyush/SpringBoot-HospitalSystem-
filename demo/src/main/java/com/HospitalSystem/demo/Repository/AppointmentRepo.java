package com.HospitalSystem.demo.Repository;

import com.HospitalSystem.demo.Entity.Appointment;
import com.HospitalSystem.demo.Entity.Doctor;
import com.HospitalSystem.demo.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AppointmentRepo extends JpaRepository<Appointment,Long> {
    @Query(value = "select a.* from " +
            "appointments" +
            " " +
            "as a left" +
            " join patients as p on a" +
            ".patient_id=p.patient_id where p" +
            ".name=:name",nativeQuery = true)
        public List<Appointment> findByPatient(@Param("name") String name);
}
