package com.clinic.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
@Entity
@Table(name="appointments")
public class Appointment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false, fetch=FetchType.LAZY) @JoinColumn(name="doctor_id",nullable=false) private Doctor doctor;
 @ManyToOne(optional=false, fetch=FetchType.LAZY) @JoinColumn(name="patient_id",nullable=false) private Patient patient;
 @NotNull @FutureOrPresent @Column(nullable=false) private LocalDateTime appointmentTime;
 @Column(nullable=false,length=30) private String status="BOOKED";
 public Appointment() {}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public Doctor getDoctor(){return doctor;} public void setDoctor(Doctor v){doctor=v;}
 public Patient getPatient(){return patient;} public void setPatient(Patient v){patient=v;}
 public LocalDateTime getAppointmentTime(){return appointmentTime;} public void setAppointmentTime(LocalDateTime v){appointmentTime=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
