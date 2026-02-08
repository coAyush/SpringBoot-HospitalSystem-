package com.HospitalSystem.demo.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name="Doctors",indexes = {@Index(name=
        "doc_indx", columnList =
        "specialization")})
@NoArgsConstructor
@Data
public class Doctor {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    Long id;
    @Column(nullable = false,updatable = true,
            length = 50)
    String name;
    @Email
    @NotNull
    @Column(unique = true)
    String email;
    @Column(nullable = false,updatable = false,name="Specialization")
    String specialization;
    @NotNull
    @Column(nullable = false, updatable = false)
    LocalDateTime createdAt;
    @OneToMany(fetch=FetchType.LAZY,mappedBy=
            "doctor")
    List<Appointment> appointments;
    @OneToMany(mappedBy="doctor",fetch=
            FetchType.LAZY)
    List<DoctorDepartment> doctorDepartments;
    @NotNull
    int capacity;
}
