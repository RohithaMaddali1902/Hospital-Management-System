package project;

import java.io.*;
import java.util.*;
import java.time.LocalDate;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HospitalManager {
    private ArrayList<Patient> patients;
    private ArrayList<Staff> staffList;
    private ArrayList<Admission> admissions;
    private HashMap<String, Integer> wardBeds;

    public HospitalManager() {
        patients = new ArrayList<>();
        staffList = new ArrayList<>();
        admissions = new ArrayList<>();
        wardBeds = new HashMap<>();

        wardBeds.put("General", 20);
        wardBeds.put("ICU", 5);
        wardBeds.put("Emergency", 10);
    }

    // Add Patient

 // Add Patient - PostgreSQL Database Integration

 public void addPatient(Scanner sc) {

     System.out.println("\n===== Add Patient =====");

     System.out.print("Enter Patient ID : ");
     String patientId = sc.next();

     System.out.print("Enter Name : ");
     sc.nextLine();
     String name = sc.nextLine();

     System.out.print("Enter Age : ");
     int age = sc.nextInt();

     System.out.print("Enter Gender : ");
     String gender = sc.next();

     sc.nextLine();
     System.out.print("Enter Disease : ");
     String disease = sc.nextLine();

     System.out.print("Enter Phone Number : ");
     String phone = sc.next();

     String checkSql = "SELECT 1 FROM patients WHERE LOWER(patient_id) = LOWER(?)";

     String insertSql = "INSERT INTO patients " +
             "(patient_id, name, age, gender, disease, phone) " +
             "VALUES (?, ?, ?, ?, ?, ?)";

     try (Connection con = DBConnection.getConnection();
          PreparedStatement checkStmt = con.prepareStatement(checkSql)) {

         checkStmt.setString(1, patientId);

         try (ResultSet rs = checkStmt.executeQuery()) {

             if (rs.next()) {
                 System.out.println("Patient ID already exists!");
                 return;
             }
         }

         try (PreparedStatement insertStmt = con.prepareStatement(insertSql)) {

             insertStmt.setString(1, patientId);
             insertStmt.setString(2, name);
             insertStmt.setInt(3, age);
             insertStmt.setString(4, gender);
             insertStmt.setString(5, disease);
             insertStmt.setString(6, phone);

             insertStmt.executeUpdate();

             Patient patient = new Patient(
                     patientId, name, age, gender, disease, phone);

             patients.add(patient);

             System.out.println("\nPatient Added Successfully!");
         }

     } catch (SQLException e) {
         System.out.println("Error Adding Patient: " + e.getMessage());
     }
 }


    // View Patients

//View Patients - PostgreSQL Database Integration

public void viewPatients() {

  System.out.println("\n===== Patient List =====");

  String sql = "SELECT * FROM patients ORDER BY patient_id";

  try (Connection con = DBConnection.getConnection();
       PreparedStatement stmt = con.prepareStatement(sql);
       ResultSet rs = stmt.executeQuery()) {

      boolean found = false;

      while (rs.next()) {

          found = true;

          System.out.println("\nPatient ID : " + rs.getString("patient_id"));
          System.out.println("Name       : " + rs.getString("name"));
          System.out.println("Age        : " + rs.getInt("age"));
          System.out.println("Gender     : " + rs.getString("gender"));
          System.out.println("Disease    : " + rs.getString("disease"));
          System.out.println("Phone      : " + rs.getString("phone"));
          System.out.println("-----------------------------");
      }

      if (!found) {
          System.out.println("No Patients Found.");
      }

  } catch (SQLException e) {
      System.out.println("Error Retrieving Patients: " + e.getMessage());
  }
}


//Search Patient - PostgreSQL Database Integration

public void searchPatient(Scanner sc) {

 System.out.println("\n===== Search Patient =====");

 System.out.print("Enter Patient ID: ");
 String id = sc.next();

 String sql = "SELECT * FROM patients WHERE LOWER(patient_id) = LOWER(?)";

 try (Connection con = DBConnection.getConnection();
      PreparedStatement stmt = con.prepareStatement(sql)) {

     stmt.setString(1, id);

     try (ResultSet rs = stmt.executeQuery()) {

         if (rs.next()) {

             System.out.println("\nPatient Found!");

             System.out.println("Patient ID : " + rs.getString("patient_id"));
             System.out.println("Name       : " + rs.getString("name"));
             System.out.println("Age        : " + rs.getInt("age"));
             System.out.println("Gender     : " + rs.getString("gender"));
             System.out.println("Disease    : " + rs.getString("disease"));
             System.out.println("Phone      : " + rs.getString("phone"));

         } else {
             System.out.println("Patient Not Found.");
         }
     }

 } catch (SQLException e) {
     System.out.println("Error Searching Patient: " + e.getMessage());
 }
}

 // Add Staff - PostgreSQL Database Integration

 public void addStaff(Scanner sc) {

     System.out.println("\n===== Add Staff =====");

     System.out.print("Enter Staff ID : ");
     String staffId = sc.next();

     sc.nextLine();

     System.out.print("Enter Name : ");
     String name = sc.nextLine();

     System.out.print("Enter Role (Doctor/Nurse/etc): ");
     String role = sc.nextLine();

     System.out.print("Enter Department : ");
     String department = sc.nextLine();

     System.out.print("Enter Phone Number : ");
     String phone = sc.next();

     String checkSql =
             "SELECT 1 FROM staff WHERE LOWER(staff_id) = LOWER(?)";

     String insertSql =
             "INSERT INTO staff (staff_id, name, role, department, phone) " +
             "VALUES (?, ?, ?, ?, ?)";

     try (Connection con = DBConnection.getConnection();
          PreparedStatement checkStmt = con.prepareStatement(checkSql)) {

         checkStmt.setString(1, staffId);

         try (ResultSet rs = checkStmt.executeQuery()) {

             if (rs.next()) {
                 System.out.println("Staff ID already exists!");
                 return;
             }
         }

         try (PreparedStatement insertStmt = con.prepareStatement(insertSql)) {

             insertStmt.setString(1, staffId);
             insertStmt.setString(2, name);
             insertStmt.setString(3, role);
             insertStmt.setString(4, department);
             insertStmt.setString(5, phone);

             insertStmt.executeUpdate();

             Staff staff = new Staff(
                     staffId, name, role, department, phone);

             staffList.add(staff);

             System.out.println("\nStaff Added Successfully!");
         }

     } catch (SQLException e) {
         System.out.println("Error Adding Staff: " + e.getMessage());
     }
 }


//View Staff - PostgreSQL Database Integration

public void viewStaff() {

  System.out.println("\n===== Staff List =====");

  String sql = "SELECT * FROM staff ORDER BY staff_id";

  try (Connection con = DBConnection.getConnection();
       PreparedStatement stmt = con.prepareStatement(sql);
       ResultSet rs = stmt.executeQuery()) {

      boolean found = false;

      while (rs.next()) {

          found = true;

          System.out.println("\nStaff ID   : " + rs.getString("staff_id"));
          System.out.println("Name       : " + rs.getString("name"));
          System.out.println("Role       : " + rs.getString("role"));
          System.out.println("Department : " + rs.getString("department"));
          System.out.println("Phone      : " + rs.getString("phone"));
          System.out.println("-----------------------------");
      }

      if (!found) {
          System.out.println("No Staff Found.");
      }

  } catch (SQLException e) {
      System.out.println("Error Retrieving Staff: " + e.getMessage());
  }
}




public void admitPatient(Scanner sc) throws InvalidAdmissionException {

    System.out.println("\n===== Admit Patient =====");

    System.out.print("Enter Admission ID: ");
    String admissionId = sc.next();

    System.out.print("Enter Patient ID: ");
    String patientId = sc.next();

    System.out.print("Enter Doctor ID: ");
    String doctorId = sc.next();

    System.out.print("Enter Ward (General/ICU/Emergency): ");
    String ward = sc.next();

    System.out.print("Enter Bed Number: ");
    String bedNumber = sc.next();

    String checkAdmission =
            "SELECT 1 FROM admissions WHERE LOWER(admission_id)=LOWER(?)";

    String checkPatient =
            "SELECT 1 FROM patients WHERE LOWER(patient_id)=LOWER(?)";

    String checkDoctor =
            "SELECT 1 FROM staff WHERE LOWER(staff_id)=LOWER(?) AND LOWER(role)='doctor'";

    String checkActive =
            "SELECT 1 FROM admissions WHERE LOWER(patient_id)=LOWER(?) AND status='Admitted'";

    String checkBed =
            "SELECT 1 FROM admissions WHERE ward=? AND bed_number=? AND status='Admitted'";

    String checkWard =
            "SELECT available_beds FROM ward_beds WHERE LOWER(ward_name)=LOWER(?) FOR UPDATE";

    String insertAdmission =
            "INSERT INTO admissions " +
            "(admission_id, patient_id, doctor_id, ward, bed_number, status, admission_date, discharge_date) " +
            "VALUES (?, ?, ?, ?, ?, 'Admitted', ?, NULL)";

    String updateBeds =
            "UPDATE ward_beds SET available_beds = available_beds - 1 " +
            "WHERE LOWER(ward_name)=LOWER(?) AND available_beds > 0";

    try (Connection con = DBConnection.getConnection()) {

        con.setAutoCommit(false);

        try {
            // Check duplicate admission ID
            try (PreparedStatement ps = con.prepareStatement(checkAdmission)) {
                ps.setString(1, admissionId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next())
                        throw new InvalidAdmissionException("Admission ID already exists.");
                }
            }

            // Check patient
            try (PreparedStatement ps = con.prepareStatement(checkPatient)) {
                ps.setString(1, patientId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next())
                        throw new InvalidAdmissionException("Patient not found.");
                }
            }

            // Check doctor
            try (PreparedStatement ps = con.prepareStatement(checkDoctor)) {
                ps.setString(1, doctorId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next())
                        throw new InvalidAdmissionException("Doctor not found.");
                }
            }

            // Check active admission
            try (PreparedStatement ps = con.prepareStatement(checkActive)) {
                ps.setString(1, patientId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next())
                        throw new InvalidAdmissionException(
                                "Patient already has an active admission.");
                }
            }

            // Check ward and available beds
            int availableBeds = 0;

            try (PreparedStatement ps = con.prepareStatement(checkWard)) {
                ps.setString(1, ward);

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next())
                        throw new InvalidAdmissionException("Invalid ward.");

                    availableBeds = rs.getInt("available_beds");
                }
            }

            if (availableBeds <= 0)
                throw new InvalidAdmissionException("No beds available.");

            // Check whether bed is already occupied
            try (PreparedStatement ps = con.prepareStatement(checkBed)) {
                ps.setString(1, ward);
                ps.setString(2, bedNumber);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next())
                        throw new InvalidAdmissionException("Bed is already occupied.");
                }
            }

            // Insert admission
            try (PreparedStatement ps = con.prepareStatement(insertAdmission)) {
                ps.setString(1, admissionId);
                ps.setString(2, patientId);
                ps.setString(3, doctorId);
                ps.setString(4, ward);
                ps.setString(5, bedNumber);
                ps.setDate(6, java.sql.Date.valueOf(LocalDate.now()));

                ps.executeUpdate();
            }

            // Update available beds
            try (PreparedStatement ps = con.prepareStatement(updateBeds)) {
                ps.setString(1, ward);
                ps.executeUpdate();
            }

            con.commit();

            System.out.println("\nPatient Admitted Successfully!");
            System.out.println("Admission ID: " + admissionId);
            System.out.println("Patient ID: " + patientId);
            System.out.println("Doctor ID: " + doctorId);
            System.out.println("Ward: " + ward);
            System.out.println("Bed Number: " + bedNumber);

        } catch (Exception e) {
            con.rollback();

            if (e instanceof InvalidAdmissionException) {
                throw (InvalidAdmissionException) e;
            }

            throw new InvalidAdmissionException(
                    "Database error: " + e.getMessage());
        }

    } catch (SQLException e) {
        throw new InvalidAdmissionException(
                "Database connection error: " + e.getMessage());
    }
}



    // Discharge Patient with Exception Handling

public void dischargePatient(Scanner sc) throws InvalidAdmissionException {

    System.out.println("\n===== Discharge Patient =====");

    System.out.print("Enter Patient ID: ");
    String patientId = sc.next();

    String findAdmission =
            "SELECT admission_id, ward FROM admissions " +
            "WHERE LOWER(patient_id)=LOWER(?) AND status='Admitted' FOR UPDATE";

    String updateAdmission =
            "UPDATE admissions SET status='Discharged', discharge_date=? " +
            "WHERE admission_id=?";

    String updateBeds =
            "UPDATE ward_beds SET available_beds = available_beds + 1 " +
            "WHERE LOWER(ward_name)=LOWER(?) AND available_beds < total_beds";

    try (Connection con = DBConnection.getConnection()) {

        con.setAutoCommit(false);

        try {
            String admissionId;
            String ward;

            try (PreparedStatement ps = con.prepareStatement(findAdmission)) {
                ps.setString(1, patientId);

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        throw new InvalidAdmissionException(
                                "No Active Admission Found for Patient ID: " + patientId);
                    }

                    admissionId = rs.getString("admission_id");
                    ward = rs.getString("ward");
                }
            }

            try (PreparedStatement ps = con.prepareStatement(updateAdmission)) {
                ps.setDate(1, java.sql.Date.valueOf(LocalDate.now()));
                ps.setString(2, admissionId);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = con.prepareStatement(updateBeds)) {
                ps.setString(1, ward);

                int updated = ps.executeUpdate();

                if (updated == 0) {
                    throw new SQLException("Unable to update ward bed count.");
                }
            }

            con.commit();

            System.out.println("\nPatient Discharged Successfully!");
            System.out.println("Admission ID: " + admissionId);
            System.out.println("Patient ID: " + patientId);
            System.out.println("Ward: " + ward);

        } catch (Exception e) {
            con.rollback();

            if (e instanceof InvalidAdmissionException) {
                throw (InvalidAdmissionException) e;
            }

            throw new InvalidAdmissionException(
                    "Database error: " + e.getMessage());
        }

    } catch (SQLException e) {
        throw new InvalidAdmissionException(
                "Database connection error: " + e.getMessage());
    }
}


//Generate Report - PostgreSQL Database Integration

public void generateReport() {

 System.out.println("\n========== HOSPITAL REPORT ==========");

 String patientSql = "SELECT COUNT(*) FROM patients";
 String staffSql = "SELECT COUNT(*) FROM staff";
 String admissionSql = "SELECT COUNT(*) FROM admissions";
 String activeSql = "SELECT COUNT(*) FROM admissions WHERE status = 'Admitted'";

 String wardSql = "SELECT ward_name, total_beds, available_beds FROM ward_beds ORDER BY ward_name";

 try (Connection con = DBConnection.getConnection()) {

     // Total Patients
     try (PreparedStatement ps = con.prepareStatement(patientSql);
          ResultSet rs = ps.executeQuery()) {

         if (rs.next()) {
             System.out.println("Total Patients       : " + rs.getInt(1));
         }
     }

     // Total Staff
     try (PreparedStatement ps = con.prepareStatement(staffSql);
          ResultSet rs = ps.executeQuery()) {

         if (rs.next()) {
             System.out.println("Total Staff          : " + rs.getInt(1));
         }
     }

     // Total Admissions
     try (PreparedStatement ps = con.prepareStatement(admissionSql);
          ResultSet rs = ps.executeQuery()) {

         if (rs.next()) {
             System.out.println("Total Admissions     : " + rs.getInt(1));
         }
     }

     // Active Admissions
     try (PreparedStatement ps = con.prepareStatement(activeSql);
          ResultSet rs = ps.executeQuery()) {

         if (rs.next()) {
             System.out.println("Active Admissions    : " + rs.getInt(1));
         }
     }

     // Ward Bed Availability
     System.out.println("\n========== AVAILABLE BEDS ==========");

     try (PreparedStatement ps = con.prepareStatement(wardSql);
          ResultSet rs = ps.executeQuery()) {

         while (rs.next()) {

             System.out.println(
                 rs.getString("ward_name") +
                 " : " + rs.getInt("available_beds") +
                 " / " + rs.getInt("total_beds")
             );
         }
     }

     System.out.println("====================================");

 } catch (SQLException e) {
     System.out.println("Error Generating Report: " + e.getMessage());
 }
}
    // Save Patient Data
    public void saveData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("patients.txt"))) {
            for (Patient patient : patients) {
                writer.write(patient.getPatientId() + ","
                        + patient.getName() + ","
                        + patient.getAge() + ","
                        + patient.getGender() + ","
                        + patient.getDisease() + ","
                        + patient.getPhone());
                writer.newLine();
            }
            System.out.println("Patient Data Saved Successfully.");
        } catch (IOException e) {
            System.out.println("Error Saving Data.");
        }
    }

    // Load Patient Data
    public void loadData() {
        patients.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader("patients.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                Patient patient = new Patient(
                        data[0], data[1], Integer.parseInt(data[2]),
                        data[3], data[4], data[5]);
                patients.add(patient);
            }
            System.out.println("Patient Data Loaded Successfully.");
        } catch (IOException e) {
            System.out.println("No Previous Data Found.");
        }
    }
}
