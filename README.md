# Hospital Management System

A console-based Hospital Management System developed using Java and PostgreSQL. The application manages patient records, hospital staff, admissions, discharges, and ward bed availability with database integration.

## Features

- **Patient Management:** Add, view, and search patient records.
- **Staff Management:** Add and view hospital staff details.
- **Patient Admission:** Admit registered patients with doctor and ward details.
- **Patient Discharge:** Discharge patients and update bed availability.
- **Validation and Exception Handling:** Handle invalid patient, doctor, and admission details.
- **Hospital Report:** Display patient count, staff count, total admissions, active admissions, and available beds.
- **Database Integration:** Store and retrieve records using PostgreSQL through JDBC.
- **Data Persistence:** Maintain records even after the application is restarted.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- PostgreSQL
- JDBC (Java Database Connectivity)
- Eclipse IDE
- pgAdmin 4

## Project Structure

```text
Hospital-Management-System/
│
├── src/
│   └── project/
│       ├── Admission.java
│       ├── DBConnection.java
│       ├── HospitalManagementSystem.java
│       ├── HospitalManager.java
│       ├── InvalidAdmissionException.java
│       ├── Patient.java
│       └── Staff.java
│
├── database.sql
├── .gitignore
└── README.md
```

## Database Setup

1. Install PostgreSQL and pgAdmin 4.
2. Create a PostgreSQL database named `hospital_Administration`.
3. Open the Query Tool for the newly created database.
4. Execute the SQL commands in `database.sql` to create the required tables and insert initial ward bed records.

### Database Tables

| Table | Description |
|---|---|
| `patients` | Stores patient information. |
| `staff` | Stores hospital staff details. |
| `admissions` | Stores patient admission and discharge details. |
| `ward_beds` | Maintains total and available beds in each ward. |

## JDBC Configuration

1. Download and add the PostgreSQL JDBC driver to your Java project's build path.
2. Configure the following environment variable in your Eclipse Run Configuration:

```text
DB_PASSWORD = your_postgresql_password
```

3. Check the database URL and username in `DBConnection.java`.
4. Run `HospitalManagementSystem.java`.

**Note:** Never share or upload your actual database password.

## Application Menu

```text
========== HOSPITAL MANAGEMENT SYSTEM ==========

1. Add Patient
2. View Patients
3. Search Patient
4. Add Staff
5. View Staff
6. Admit Patient
7. Discharge Patient
8. Generate Report
0. Exit
```

## Sample Output

```text
========== HOSPITAL REPORT ==========

Total Patients       : 1
Total Staff          : 1
Total Admissions     : 1
Active Admissions    : 0

========== AVAILABLE BEDS ==========

Emergency : 10 / 10
General   : 20 / 20
ICU       : 5 / 5

====================================
```

## Author

**Rohitha Maddali**

Electronics and Communication Engineering Undergraduate
