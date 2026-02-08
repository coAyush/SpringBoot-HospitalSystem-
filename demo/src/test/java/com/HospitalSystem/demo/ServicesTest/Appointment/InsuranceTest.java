package com.HospitalSystem.demo.ServicesTest.Appointment;

import com.HospitalSystem.demo.Entity.Enums.BloodGroup;
import com.HospitalSystem.demo.Entity.Enums.Genders;
import com.HospitalSystem.demo.Entity.Insurance;
import com.HospitalSystem.demo.Entity.Patient;
import com.HospitalSystem.demo.Repository.InsuranceRepo;
import com.HospitalSystem.demo.Repository.PatientRepo;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@DataJpaTest
public class InsuranceTest {
    @Autowired
    InsuranceRepo insuranceRepo;
    @Autowired
    PatientRepo patientRepo;

    @BeforeEach
    public void setup() {
        Insurance insurance1 = new Insurance();
        insurance1.setPolicyNumber("POL-998877");
        insurance1.setProvider("Blue Cross");
        insurance1.setValid(LocalDate.of(2030, 12, 31)); // Future date
        insurance1.setCreatedAt(LocalDateTime.now());
        insuranceRepo.save(insurance1);
        //Patient 1
        Patient patient1 = new Patient();
        patient1.setName("John Doe");
        patient1.setEmail("john.doe@example.com");
        patient1.setDOB(LocalDate.of(1990, 5, 15));
        patient1.setCreatedAt(LocalDateTime.now());
        //patient1.setAppointments(null);
        patient1.setGender(Genders.MALE);
        patient1.setBloodGroup(BloodGroup.A_Positive);
        patient1.setInsurance_id(insurance1);
        patientRepo.save(patient1);
        //
        Patient patient2 = new Patient();
        patient2.setName("Jane Smith");
        patient2.setEmail("jane.smith@example.com");
        patient2.setDOB(LocalDate.of(1995, 8, 20));
        patient2.setCreatedAt(LocalDateTime.now());
        patient2.setGender(Genders.FEMALE);
        patient2.setBloodGroup(BloodGroup.O_Negative);
        patientRepo.save(patient2);
    }
    @Test
    public void findInsuranceById(){
        List<Patient>p=patientRepo.findInsurancsIssued();
        Assertions.assertThat(p).isNotEmpty();
        System.out.println(p);
    }
    @Test
    public void findInsuranceByName(){
        List<Insurance>in=insuranceRepo.findByPatientName("John Doe");
        Assertions.assertThat(in).isNotEmpty();
        System.out.println(in);
    }

}
