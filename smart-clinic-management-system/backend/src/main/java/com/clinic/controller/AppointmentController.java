package com.clinic.controller;
import com.clinic.model.Appointment;
import com.clinic.service.AppointmentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.Map;
@RestController @RequestMapping("/api/appointments") @CrossOrigin(origins="*")
public class AppointmentController {
 private final AppointmentService service;
 public AppointmentController(AppointmentService service){this.service=service;}
 public record BookingRequest(@NotNull Long doctorId,@NotNull Long patientId,@NotNull @FutureOrPresent LocalDateTime appointmentTime){}
 @PostMapping public ResponseEntity<?> book(@Valid @RequestBody BookingRequest request){
  Appointment saved=service.book(request.doctorId(),request.patientId(),request.appointmentTime());
  return ResponseEntity.status(201).body(Map.of("message","Appointment booked","appointmentId",saved.getId()));
 }
}
