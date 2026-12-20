
-- Hospital Management System
-- PostgreSQL Database Setup

-- 1. Patients Table
CREATE TABLE patients (
    patient_id VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT CHECK (age > 0),
    gender VARCHAR(15),
    disease VARCHAR(100),
    phone VARCHAR(15)
);

-- 2. Staff Table
CREATE TABLE staff (
    staff_id VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    role VARCHAR(50),
    department VARCHAR(50),
    phone VARCHAR(15)
);

-- 3. Admissions Table
CREATE TABLE admissions (
    admission_id VARCHAR(20) PRIMARY KEY,
    patient_id VARCHAR(20) REFERENCES patients(patient_id),
    doctor_id VARCHAR(20) REFERENCES staff(staff_id),
    ward VARCHAR(30),
    bed_number VARCHAR(20),
    status VARCHAR(20),
    admission_date DATE,
    discharge_date DATE
);

-- 4. Ward Beds Table
CREATE TABLE ward_beds (
    ward_name VARCHAR(30) PRIMARY KEY,
    total_beds INT NOT NULL,
    available_beds INT NOT NULL
);

-- 5. Insert Initial Ward Bed Details
INSERT INTO ward_beds VALUES
('General', 20, 20),
('ICU', 5, 5),
('Emergency', 10, 10);
