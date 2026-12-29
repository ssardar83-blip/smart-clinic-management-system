# Coursera evidence checklist

Capture these from your own running system; save them under `frontend/evidence/` or
the repository's `screenshots/` directory.

- Q13: Admin portal login page
- Q14: Doctor portal login page
- Q15: Patient portal login page
- Q16: Admin successfully adds a doctor (requires implemented admin POST endpoint)
- Q17: Patient searches and finds a doctor
- Q18: Doctor views their appointments (requires doctor authentication and schedule UI)
- Q19: Run `SHOW TABLES;`
- Q20: Run `SELECT * FROM patients LIMIT 5;`
- Q21: `CALL GetDailyAppointmentReportByDoctor(1, '2026-12-30');`
- Q22: `CALL GetDoctorWithMostPatientsByMonth(2026, 12);`
- Q23: `CALL GetDoctorWithMostPatientsByYear(2026);`
- Q24: `curl http://localhost:8080/api/doctors`
- Q25: Login first, then call `GET /api/patients/me/appointments` with the returned bearer token.
- Q26: `curl "http://localhost:8080/api/doctors/specialty?name=Cardiology"`

Only use actual output from your own environment. Do not fabricate database or API results.
