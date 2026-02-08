package com.HospitalSystem.demo.ServicesTest.Appointment;

import com.HospitalSystem.demo.Entity.Department;
import com.HospitalSystem.demo.Entity.Doctor;
import com.HospitalSystem.demo.Entity.DoctorDepartment;
import com.HospitalSystem.demo.Repository.DepartmentRepo;
import com.HospitalSystem.demo.Repository.DoctorDeptRepo;
import com.HospitalSystem.demo.Repository.DoctorRepo;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDateTime;

@DataJpaTest
public class DepartmentDoctorTest {
    @Autowired
    DepartmentRepo departmentRepo;
    @Autowired
    DoctorRepo doctorRepo;
    @Autowired
    DoctorDeptRepo doctorDeptRepo;
    @BeforeEach
    void persistDoctorAndDepartment() {
        Doctor doctor = new Doctor();
        // --- 1. Create Departments ---
        Department cardio = new Department();
        cardio.setName("Cardiology");
        cardio.setCreated_at(LocalDateTime.now());
        cardio = departmentRepo.save(cardio);

        Department neuro = new Department();
        neuro.setName("Neurology");
        neuro.setCreated_at(LocalDateTime.now());
        neuro = departmentRepo.save(neuro);

        // --- 2. Create Doctors ---
        Doctor doc1 = new Doctor();
        doc1.setName("Dr. Stephen Strange");
        doc1.setEmail("strange@marvel.com");
        doc1.setCreatedAt(LocalDateTime.now());
        doc1.setSpecialization("cardiology");
        doc1 = doctorRepo.save(doc1);

        Doctor doc2 = new Doctor();
        doc2.setName("Dr. Gregory House");
        doc2.setEmail("house@md.com");
        doc2.setSpecialization("neurology");
        doc2.setCreatedAt(LocalDateTime.now());
        doc2 = doctorRepo.save(doc2);

        DoctorDepartment link1= new DoctorDepartment();
        link1.setDoctor(doc1);
        link1.setDepartment(cardio);
        doctorDeptRepo.save(link1);
        DoctorDepartment link2= new DoctorDepartment();
        link2.setDoctor(doc2);
        link2.setDepartment(neuro);
        doctorDeptRepo.save(link2);
    }
    @Test
    void getDoctors(){
        Assertions.assertThat(doctorDeptRepo.findByDepartment("cardio")).isNotNull();
        System.out.println(doctorDeptRepo.findByDepartment("Cardiology"));
    }
}
