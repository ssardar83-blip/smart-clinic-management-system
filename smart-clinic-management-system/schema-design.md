# MySQL Schema Design

## Tables
The schema uses five core tables: `users`, `doctors`, `patients`, `appointments`,
and `prescriptions`.

- `users` stores login identity and role.
- `doctors` and `patients` extend a user record (one-to-one).
- `appointments` links one doctor and one patient (many appointments per doctor/patient).
- `prescriptions` belongs to an appointment and is authored by a doctor.

See `database/schema.sql` for executable DDL, field types, constraints, and foreign keys.
