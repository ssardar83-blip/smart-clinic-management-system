package com.clinic.repository;
import com.clinic.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
 List<Appointment> findByDoctorIdAndAppointmentTimeBetween(Long doctorId, java.time.LocalDateTime start, java.time.LocalDateTime end);
 List<Appointment> findByPatientIdOrderByAppointmentTimeDesc(Long patientId);
}
