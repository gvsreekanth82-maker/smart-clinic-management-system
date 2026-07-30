# Smart Clinic Management System - User Stories

## Doctor User Stories

### US-001: Doctor Login

**Role:** Doctor

**Story:**
As a doctor, I want to securely log into the system so that I can access my dashboard.

**Acceptance Criteria:**

- Doctor can login using email and password.
- System validates credentials.
- System generates JWT authentication token.
- Invalid credentials show an error message.

**Priority:** High

**Story Points:** 5


---

### US-002: View Patient Appointments

**Role:** Doctor

**Story:**
As a doctor, I want to view my scheduled appointments so that I can prepare for patient consultations.

**Acceptance Criteria:**

- Doctor can view appointments assigned to them.
- Appointments display patient name, date, and time.
- Results can be filtered by date.

**Priority:** High

**Story Points:** 5


---

### US-003: View Available Time Slots

**Role:** Doctor

**Story:**
As a doctor, I want to manage my available slots so patients can book appointments.

**Acceptance Criteria:**

- Doctor can view available appointment times.
- Available slots are returned by date.
- Booked slots are unavailable.

**Priority:** Medium

**Story Points:** 3


---

# Patient User Stories


### US-004: Patient Registration

**Role:** Patient

**Story:**
As a patient, I want to create an account so that I can use clinic services.

**Acceptance Criteria:**

- Patient can register with name, email, phone, and password.
- Email must be unique.
- Patient information is stored securely.

**Priority:** High

**Story Points:** 5



---

### US-005: Search Doctor

**Role:** Patient

**Story:**
As a patient, I want to search doctors by speciality so that I can choose the appropriate doctor.

**Acceptance Criteria:**

- Patient can search doctors.
- Results show doctor name and speciality.
- Available doctors are displayed.

**Priority:** High

**Story Points:** 5



---

### US-006: Book Appointment

**Role:** Patient

**Story:**
As a patient, I want to book appointments so that I can consult a doctor.

**Acceptance Criteria:**

- Patient selects doctor and available time.
- Appointment is saved.
- Confirmation message is displayed.

**Priority:** High

**Story Points:** 8



---

# Admin User Stories


### US-007: Admin Login

**Role:** Admin

**Story:**
As an admin, I want to login so that I can manage clinic operations.

**Acceptance Criteria:**

- Admin authentication is required.
- Admin receives access token.

**Priority:** High

**Story Points:** 3



---

### US-008: Add Doctor

**Role:** Admin

**Story:**
As an admin, I want to add doctors so that doctors can use the clinic system.

**Acceptance Criteria:**

- Admin can create doctor accounts.
- Doctor details are stored in database.
- Doctor appears in search results.

**Priority:** High

**Story Points:** 5