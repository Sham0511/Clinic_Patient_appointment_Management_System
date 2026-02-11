
# **Clinic Patient Appointment Management System (JDBC – Oracle 11g)**

## 📌 Project Overview

This is a **console-based Java application** built using **JDBC and Oracle 11g** that allows a clinic administrator to:

* Add new patients
* View patient details
* View all patients
* Book appointments (transactional)
* Cancel appointments
* Remove patient records (only if no active appointments exist)

The project follows a **layered architecture** with:

* **Bean layer** → Entity classes
* **DAO layer** → Database operations
* **Service layer** → Business logic + transactions
* **Utility layer** → Database connection + custom exceptions
* **Main class** → Console execution

---

## 🏗️ Project Structure

```
src/
 ├── com.clinic.app
 │   └── ClinicMain.java
 ├── com.clinic.bean
 │   ├── Patient.java
 │   └── Appointment.java
 ├── com.clinic.dao
 │   ├── PatientDAO.java
 │   └── AppointmentDAO.java
 ├── com.clinic.service
 │   └── ClinicService.java
 └── com.clinic.util
     ├── DBUtil.java
     ├── ValidationException.java
     ├── AppointmentSlotUnavailableException.java
     └── ActiveAppointmentException.java
```

---

# 🗄️ **Database Setup (Oracle 11g)**


## **Step 2 – Create Tables**

### **PATIENT_TBL**

```sql
CREATE TABLE patient_tbl (
    patient_id    VARCHAR2(12) PRIMARY KEY,
    patient_name  VARCHAR2(100) NOT NULL,
    age           NUMBER(3) CHECK (age BETWEEN 1 AND 120),
    gender        VARCHAR2(10) CHECK (gender IN ('Male','Female','Other')),
    phone         VARCHAR2(15) UNIQUE
);
```

### **APPOINTMENT_TBL**

```sql
CREATE TABLE appointment_tbl (
    appointment_id    NUMBER(8) PRIMARY KEY,
    patient_id        VARCHAR2(12),
    doctor_id         VARCHAR2(10),
    appointment_date  DATE,
    appointment_time  VARCHAR2(10),
    status            VARCHAR2(10) CHECK (status IN ('ACTIVE','CANCELLED')),

    CONSTRAINT fk_patient
        FOREIGN KEY (patient_id)
        REFERENCES patient_tbl(patient_id)
);
```

---

## **Step 3 – Create Sequence (For Appointment ID)**

```sql
CREATE SEQUENCE appointment_seq
START WITH 40001
INCREMENT BY 1
NOCACHE
NOCYCLE;
```

---

## **Step 4 – Insert Sample Data**

### Insert Patients

```sql
INSERT INTO patient_tbl VALUES
('PT1001', 'Suresh Kumar', 45, 'Male', '9876543210');

INSERT INTO patient_tbl VALUES
('PT1002', 'Anita Sharma', 32, 'Female', '9123412345');

INSERT INTO patient_tbl VALUES
('PT1003', 'Ravi Singh', 28, 'Male', '9988776655');

COMMIT;
```
## output
<img width="408" height="173" alt="image" src="https://github.com/user-attachments/assets/04eeebeb-7d3d-43e3-bbc2-973b3b7722cf" />
