package com.HospitalSystem.demo.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@Table(name="Insurance")
public class Insurance {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    Long id;
    @NotBlank
    String provider;
@Column(nullable=false,unique=true)
String policyNumber;
    @OneToMany(fetch= FetchType.LAZY, mappedBy =
            "insurance_id")
    List<Patient> patients;
    @Column(name="Expiry")
    @NotNull
    LocalDate valid;
    @Column(nullable = false,updatable = false)
    LocalDateTime createdAt;
}
