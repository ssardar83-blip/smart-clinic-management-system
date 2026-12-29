package com.clinic.controller;
import com.clinic.model.*;
import com.clinic.repository.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/prescriptions") @CrossOrigin(origins="*")
public class PrescriptionController {
 private final PrescriptionRepository prescriptions; private final AppointmentRepository appointments; private final DoctorRepository doctors;
 public PrescriptionController(PrescriptionRepository p,AppointmentRepository a,DoctorRepository d){prescriptions=p;appointments=a;doctors=d;}
 public record PrescriptionRequest(Long appointmentId,Long doctorId,@NotBlank String details){}
 @PostMapping public ResponseEntity<?> create(@RequestHeader(value="Authorization",required=false) String token,@Valid @RequestBody PrescriptionRequest r){
  if(token==null || !token.startsWith("Bearer ")) return ResponseEntity.status(401).body(Map.of("error","Valid token required"));
  try{
   Prescription p=new Prescription();p.setAppointment(appointments.findById(r.appointmentId()).orElseThrow());p.setDoctor(doctors.findById(r.doctorId()).orElseThrow());p.setDetails(r.details());
   Prescription saved=prescriptions.save(p);return ResponseEntity.status(201).body(Map.of("message","Prescription saved","id",saved.getId()));
  }catch(RuntimeException ex){return ResponseEntity.badRequest().body(Map.of("error","Unable to save prescription"));}
 }
}
