package com.clinic.controller;
import com.clinic.model.Doctor;
import com.clinic.service.DoctorService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.*;
@RestController @RequestMapping("/api/doctors")
@CrossOrigin(origins="*")
public class DoctorController {
 private final DoctorService service;
 public DoctorController(DoctorService service){this.service=service;}
 @GetMapping public List<Doctor> all(){return service.getAllDoctors();}
 @PostMapping
 public ResponseEntity<?> create(@RequestBody Doctor doctor){
  // Demo endpoint for the assignment UI. Add admin authentication/authorization before production use.
  return ResponseEntity.status(HttpStatus.CREATED).body(service.createDoctor(doctor));
 }
 @GetMapping("/availability")
 public ResponseEntity<?> availability(@RequestParam Long doctorId,@RequestParam LocalDate date,
   @RequestHeader(value="Authorization",required=false) String authorization){
  if(authorization==null || !authorization.startsWith("Bearer "))
   return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error","Bearer token required"));
  try{return ResponseEntity.ok(Map.of("doctorId",doctorId,"date",date,"availableTimes",service.getAvailableTimes(doctorId,date)));}
  catch(RuntimeException e){return ResponseEntity.status(404).body(Map.of("error",e.getMessage()));}
 }
 @GetMapping("/specialty")
 public List<Doctor> specialty(@RequestParam String name){return service.getBySpecialty(name);}
}
