package com.clinic.controller;
import com.clinic.repository.PatientRepository;
import com.clinic.service.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/patients") @CrossOrigin(origins="*")
public class PatientController {
 private final PatientRepository patients; private final AppointmentService appointments; private final TokenService tokens;
 public PatientController(PatientRepository p,AppointmentService a,TokenService t){patients=p;appointments=a;tokens=t;}
 @PostMapping("/login") public ResponseEntity<?> login(@RequestBody Map<String,String> body){
  return patients.findByEmailIgnoreCase(body.get("email")).map(p->ResponseEntity.ok(Map.of("token",tokens.generateToken(p.getEmail()),"patientId",p.getId())))
   .orElseGet(()->ResponseEntity.status(401).body(Map.of("error","Invalid credentials")));
 }
 @GetMapping("/me/appointments") public ResponseEntity<?> myAppointments(@RequestHeader(value="Authorization",required=false) String auth){
  if(auth==null || !auth.startsWith("Bearer ")) return ResponseEntity.status(401).body(Map.of("error","Bearer token required"));
  try {String email=tokens.getEmail(auth.substring(7));var patient=patients.findByEmailIgnoreCase(email).orElseThrow();return ResponseEntity.ok(appointments.getPatientAppointments(patient.getId()));}
  catch(RuntimeException e){return ResponseEntity.status(401).body(Map.of("error","Invalid token"));}
 }
}
