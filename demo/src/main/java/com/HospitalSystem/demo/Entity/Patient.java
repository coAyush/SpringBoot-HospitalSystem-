package com.HospitalSystem.demo.Entity;

import com.HospitalSystem.demo.Entity.Enums.BloodGroup;
import com.HospitalSystem.demo.Entity.Enums.Genders;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name="Patients",uniqueConstraints =
@UniqueConstraint(name="DOB",columnNames = {
        "DOB","Name"}),indexes =
        {@Index(name="indx_dob",columnList =
                "DOB")})
@NoArgsConstructor
public class Patient {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="Patient_ID")
    Long id;
    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    Genders Gender;
    @Column(nullable=false)
    @Past
    @JsonFormat(pattern ="dd-MM-yyyy")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    LocalDate DOB;
    @Email
    @NotBlank
    String Email;
    @Column(nullable=false, length=50,updatable=false)
    String Name;
    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    BloodGroup BloodGroup;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="Insurance_id")
    Insurance insurance_id;
    @Column(nullable=false,name="Created_At",
            updatable=false)
    LocalDateTime createdAt;
    @OneToMany(mappedBy="patient_id",fetch=FetchType.LAZY)
    List<Appointment> appointments;

}
