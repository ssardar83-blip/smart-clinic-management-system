package com.clinic.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
@Table(name="patients")
public class Patient {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) @NotBlank private String name;
 @Column(nullable=false, unique=true) @Email @NotBlank private String email;
 @Column(unique=true) private String phone;
 public Patient() {}
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
}
