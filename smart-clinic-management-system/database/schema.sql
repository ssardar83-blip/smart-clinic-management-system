CREATE DATABASE IF NOT EXISTS smart_clinic;
USE smart_clinic;

CREATE TABLE IF NOT EXISTS doctors (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 name VARCHAR(120) NOT NULL,
 email VARCHAR(160) NOT NULL UNIQUE,
 specialty VARCHAR(100) NOT NULL,
 phone VARCHAR(30)
);
CREATE TABLE IF NOT EXISTS doctor_available_times (
 doctor_id BIGINT NOT NULL,
 available_time VARCHAR(40) NOT NULL,
 PRIMARY KEY (doctor_id, available_time),
 CONSTRAINT fk_time_doctor FOREIGN KEY (doctor_id) REFERENCES doctors(id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS patients (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 name VARCHAR(120) NOT NULL,
 email VARCHAR(160) NOT NULL UNIQUE,
 phone VARCHAR(30) UNIQUE
);
CREATE TABLE IF NOT EXISTS appointments (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 doctor_id BIGINT NOT NULL,
 patient_id BIGINT NOT NULL,
 appointment_time DATETIME NOT NULL,
 status VARCHAR(30) NOT NULL DEFAULT 'BOOKED',
 CONSTRAINT fk_appointment_doctor FOREIGN KEY (doctor_id) REFERENCES doctors(id),
 CONSTRAINT fk_appointment_patient FOREIGN KEY (patient_id) REFERENCES patients(id)
);
CREATE TABLE IF NOT EXISTS prescriptions (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 appointment_id BIGINT NOT NULL UNIQUE,
 doctor_id BIGINT NOT NULL,
 details VARCHAR(3000) NOT NULL,
 created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
 CONSTRAINT fk_prescription_appointment FOREIGN KEY (appointment_id) REFERENCES appointments(id),
 CONSTRAINT fk_prescription_doctor FOREIGN KEY (doctor_id) REFERENCES doctors(id)
);

INSERT IGNORE INTO doctors(name,email,specialty,phone) VALUES
('Aarav Mehta','aarav.mehta@clinic.test','Cardiology','9000000001'),
('Ananya Rao','ananya.rao@clinic.test','Dermatology','9000000002'),
('Rohan Shah','rohan.shah@clinic.test','Pediatrics','9000000003'),
('Mira Iyer','mira.iyer@clinic.test','Orthopedics','9000000004');
INSERT IGNORE INTO patients(name,email,phone) VALUES
('Priya Patel','priya.patel@clinic.test','9100000001'),
('Kabir Singh','kabir.singh@clinic.test','9100000002'),
('Isha Nair','isha.nair@clinic.test','9100000003'),
('Dev Kumar','dev.kumar@clinic.test','9100000004'),
('Neha Das','neha.das@clinic.test','9100000005');
INSERT IGNORE INTO doctor_available_times(doctor_id,available_time)
SELECT id,'09:00-12:00' FROM doctors;
