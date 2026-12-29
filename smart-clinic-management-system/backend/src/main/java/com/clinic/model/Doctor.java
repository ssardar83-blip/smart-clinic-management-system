package com.clinic.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.*;
@Entity
@Table(name="doctors")
public class Doctor {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false, length=120) @NotBlank private String name;
 @Column(nullable=false, unique=true, length=160) @Email @NotBlank private String email;
 @Column(nullable=false, length=100) @NotBlank private String specialty;
 @Column(length=30) private String phone;
 @ElementCollection(fetch=FetchType.EAGER)
 @CollectionTable(name="doctor_available_times", joinColumns=@JoinColumn(name="doctor_id"))
 @Column(name="available_time", nullable=false)
 private Set<String> availableTimes = new HashSet<>();
 public Doctor() {}
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getName(){return name;} public void setName(String name){this.name=name;}
 public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
 public String getSpecialty(){return specialty;} public void setSpecialty(String specialty){this.specialty=specialty;}
 public String getPhone(){return phone;} public void setPhone(String phone){this.phone=phone;}
 public Set<String> getAvailableTimes(){return availableTimes;} public void setAvailableTimes(Set<String> v){this.availableTimes=v;}
}
