package com.HospitalSystem.demo.ServicesTest.Appointment;

import com.HospitalSystem.demo.Entity.Appointment;
import com.HospitalSystem.demo.Entity.Doctor;
import com.HospitalSystem.demo.Entity.Enums.BloodGroup;
import com.HospitalSystem.demo.Entity.Enums.Genders;
import com.HospitalSystem.demo.Entity.Enums.Status;
import com.HospitalSystem.demo.Entity.Patient;
import com.HospitalSystem.demo.Repository.AppointmentRepo;
import com.HospitalSystem.demo.Repository.DoctorRepo;
import com.HospitalSystem.demo.Repository.PatientRepo;
import org.assertj.core.api.*;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;


@DataJpaTest
class AppointmentTest {

    @Autowired
    AppointmentRepo appointmentRepo;

    @Autowired
    PatientRepo patientRepo;

    @Autowired
    DoctorRepo doctorRepo;

    @BeforeEach
    void shouldPersistAppointmentWithDoctorAndPatient() {

        Patient patient = new Patient();
        patient.setDOB(LocalDate.of(2002, 2, 12));
        patient.setBloodGroup(BloodGroup.A_Negative);
        patient.setEmail("chowdh@gmail.com");
        patient.setCreatedAt(LocalDateTime.now());
        patient.setGender(Genders.MALE);
        patient.setName("John Doe");

        patient = patientRepo.save(patient); // managed


        Doctor doctor = new Doctor();
        doctor.setCapacity(5);
        doctor.setCreatedAt(LocalDateTime.now());
        doctor.setName("Changan");
        doctor.setSpecialization("ms");
        doctor.setEmail("d@gmail.com");

        doctor = doctorRepo.save(doctor); // managed

        // 3️⃣ Save Appointment
        Appointment appointment = new Appointment();
        appointment.setAppointment_date(LocalDateTime.now());
        appointment.setCreatedAt(LocalDateTime.now());
        appointment.setStatus(Status.APPROVED);
        appointment.setReason("Checkup");
        appointment.setDoctor(doctor);
        appointment.setPatient_id(patient);

        Appointment saved = appointmentRepo.save(appointment);

        // 4️⃣ Assertions (THIS is the test)
        Assertions.assertThat(saved.getAppointment_id()).isNotNull();
        Assertions.assertThat(saved.getDoctor().getId()).isEqualTo(doctor.getId());
        Assertions.assertThat(saved.getPatient_id().getId()).isEqualTo(patient.getId());
    }
    @Test
    void findAppointmet(){
        List<Appointment> results=
                appointmentRepo.findByPatient(
                        "John Doe");
        System.out.println(results);
        System.out.println(Assertions.assertThat(results).isNotNull());
    }
}
