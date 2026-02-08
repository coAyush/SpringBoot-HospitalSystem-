package com.HospitalSystem.demo.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name="Doctor_Department", indexes ={
@Index(name="doc_indx",
        columnList = "Doctor_ID"),@Index(name=
        "dept_indx",columnList ="Department_ID")})
public class DoctorDepartment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="Doctor_ID",nullable=false)
    Doctor  doctor;
    @ManyToOne()
    @JoinColumn(name="Department_ID",nullable= false)
    Department  department;
}
