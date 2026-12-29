package com.clinic.service;
import com.clinic.model.Doctor;
import com.clinic.repository.DoctorRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
@Service
public class DoctorService {
 private final DoctorRepository doctors;
 public DoctorService(DoctorRepository doctors){this.doctors=doctors;}
 public List<Doctor> getAllDoctors(){return doctors.findAll();}
 public Doctor createDoctor(Doctor doctor){return doctors.save(doctor);}
 public List<Doctor> getBySpecialty(String specialty){return doctors.findBySpecialtyIgnoreCase(specialty);}
 public List<String> getAvailableTimes(Long doctorId, LocalDate date){
  Doctor d=doctors.findById(doctorId).orElseThrow(()->new IllegalArgumentException("Doctor not found"));
  return d.getAvailableTimes().stream().sorted().toList();
 }
 public boolean validateDoctorLogin(String email,String password){
  // Replace with UserDetails/BCrypt authentication for production.
  return email!=null && password!=null && doctors.findAll().stream().anyMatch(d->d.getEmail().equalsIgnoreCase(email));
 }
}
