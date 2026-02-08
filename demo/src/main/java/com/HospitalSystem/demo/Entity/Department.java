package com.HospitalSystem.demo.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name="Department",indexes = {@Index(name=
        "dept_indx", columnList =
        "name")})
@NoArgsConstructor
@Data
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(nullable=false, unique=true)
    String name;
    @Column(nullable=false)
    LocalDateTime created_at;

    @OneToMany(mappedBy="department",fetch=
            FetchType.LAZY)
    List<DoctorDepartment> doctorDepartments;}
