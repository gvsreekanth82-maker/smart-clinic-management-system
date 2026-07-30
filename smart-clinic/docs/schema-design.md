# Smart Clinic Database Design

Database: MySQL


## Doctor Table



| Field | Type | Description |
|---|---|---|
| id | BIGINT | Primary Key |
| name | VARCHAR(100) | Doctor Name |
| email | VARCHAR(100) | Unique Email |
| password | VARCHAR(255) | Password |
| phone | VARCHAR(20) | Phone Number |
| speciality | VARCHAR(100) | Medical speciality |
| qualification | VARCHAR(100) | Qualification |
| experience | INT | Years of experience |


## Patient Table

| Field | Type | Description |
|---|---|---|
| id | BIGINT | Primary Key |
| name | VARCHAR(100) | Patient Name |
| email | VARCHAR(100) | Unique Email |
| phone | VARCHAR(20) | Phone Number |
| password | VARCHAR(255) | Password |
| age | INT | Patient Age |
| gender | VARCHAR(20) | Gender |
| address | VARCHAR(255) | Address |


## Appointment Table

| Field | Type | Description |
|---|---|---|
| id | BIGINT | Primary Key |
| doctor_id | BIGINT | Doctor Foreign Key |
| patient_id | BIGINT | Patient Foreign Key |
| appointment_time | DATETIME | Appointment Date and Time |
| status | VARCHAR(50) | Appointment Status |
| symptoms | TEXT | Patient Symptoms |

Relationship:
- appointment.doctor_id references doctor.id
- appointment.patient_id references patient.id


## Prescription Table

| Field | Type | Description |
|---|---|---|
| id | BIGINT | Primary Key |
| appointment_id | BIGINT | Appointment Foreign Key |
| medicines | TEXT | Medicines Details |
| instructions | TEXT | Doctor Instructions |


Relationship:

- prescription.appointment_id references appointment.id


## Admin Table

| Field | Type | Description |
|---|---|---|
| id | BIGINT | Primary Key |
| username | VARCHAR(100) | Admin Username |
| email | VARCHAR(100) | Admin Email |
| password | VARCHAR(255) | Password |