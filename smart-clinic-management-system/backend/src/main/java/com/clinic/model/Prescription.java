package com.clinic.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
@Entity @Table(name="prescriptions")
public class Prescription {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(optional=false) @JoinColumn(name="appointment_id",unique=true) private Appointment appointment;
 @ManyToOne(optional=false) @JoinColumn(name="doctor_id") private Doctor doctor;
 @NotBlank @Column(nullable=false,length=3000) private String details;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Prescription() {}
 public Long getId(){return id;} public Appointment getAppointment(){return appointment;} public void setAppointment(Appointment v){appointment=v;}
 public Doctor getDoctor(){return doctor;} public void setDoctor(Doctor v){doctor=v;}
 public String getDetails(){return details;} public void setDetails(String v){details=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
