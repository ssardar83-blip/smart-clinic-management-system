package com.clinic.service;
import com.clinic.model.*;
import com.clinic.repository.*;
import org.springframework.stereotype.Service;
import java.time.*;
import java.util.List;
@Service
public class AppointmentService {
 private final AppointmentRepository appointments; private final DoctorRepository doctors; private final PatientRepository patients;
 public AppointmentService(AppointmentRepository a,DoctorRepository d,PatientRepository p){appointments=a;doctors=d;patients=p;}
 public Appointment book(Long doctorId,Long patientId,LocalDateTime time){
  Doctor doctor=doctors.findById(doctorId).orElseThrow();
  Patient patient=patients.findById(patientId).orElseThrow();
  Appointment a=new Appointment(); a.setDoctor(doctor);a.setPatient(patient);a.setAppointmentTime(time);
  return appointments.save(a);
 }
 public List<Appointment> getDoctorAppointments(Long doctorId,LocalDate date){
  return appointments.findByDoctorIdAndAppointmentTimeBetween(doctorId,date.atStartOfDay(),date.plusDays(1).atStartOfDay().minusNanos(1));
 }
 public List<Appointment> getPatientAppointments(Long patientId){return appointments.findByPatientIdOrderByAppointmentTimeDesc(patientId);}
}
