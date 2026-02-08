package com.HospitalSystem.demo.Entity;

import com.HospitalSystem.demo.Entity.Enums.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.NoArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;
@Entity
@Data
@NoArgsConstructor
@Table(name="Appointments",
        indexes = {
                @Index(name="idx_appointment_patient", columnList="patient_id"),
                @Index(name="idx_appointment_doctor", columnList="Doctor_ID"),
                @Index(name=
                        "idx_appointment_date",
                        columnList="appointment_date")})
public class Appointment {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    Long appointment_id;
    @Column(nullable=false)
    LocalDateTime appointment_date;
    @Enumerated(EnumType.STRING)
    @Column(nullable=false,updatable=true)
    Status status;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable =false)
    Patient patient_id;
    @NotBlank
    String reason;
    @Column(nullable = false, updatable = false)
    LocalDateTime createdAt;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(nullable=false,name= "doctor_id")
    Doctor doctor;
}
