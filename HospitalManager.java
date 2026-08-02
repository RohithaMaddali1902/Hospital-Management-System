package project;

import java.io.*;
import java.util.*;
import java.time.LocalDate;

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
    public void addPatient(Scanner sc) {
        System.out.println("\n===== Add Patient =====");
        System.out.print("Enter Patient ID : ");
        String patientId = sc.next();

        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(patientId)) {
                System.out.println("Patient ID already exists!");
                return;
            }
        }

        sc.nextLine(); 
        System.out.print("Enter Name : ");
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

        Patient patient = new Patient(patientId, name, age, gender, disease, phone);
        patients.add(patient);

        System.out.println("\nPatient Added Successfully!");
    }

    // View Patients
    public void viewPatients() {
        System.out.println("\n===== Patient List =====");
        if (patients.isEmpty()) {
            System.out.println("No Patients Found.");
            return;
        }
        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }

    // Search Patient
    public void searchPatient(Scanner sc) {
        System.out.print("\nEnter Patient ID : ");
        String id = sc.next();
        for (Patient patient : patients) {
            if (patient.getPatientId().equalsIgnoreCase(id)) {
                System.out.println("\nPatient Found");
                System.out.println(patient);
                return;
            }
        }
        System.out.println("Patient Not Found.");
    }

    // Add Staff
    public void addStaff(Scanner sc) {
        System.out.println("\n===== Add Staff =====");
        System.out.print("Enter Staff ID : ");
        String staffId = sc.next();

        for (Staff s : staffList) {
            if (s.getStaffId().equalsIgnoreCase(staffId)) {
                System.out.println("Staff ID already exists!");
                return;
            }
        }

        sc.nextLine(); 
        System.out.print("Enter Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Role (Doctor/Nurse/etc): ");
        String role = sc.nextLine();

        System.out.print("Enter Department : ");
        String department = sc.nextLine();

        System.out.print("Enter Phone Number : ");
        String phone = sc.next();

        Staff staff = new Staff(staffId, name, role, department, phone);
        staffList.add(staff);

        System.out.println("\nStaff Added Successfully!");
    }

    // View Staff
    public void viewStaff() {
        System.out.println("\n===== Staff List =====");
        if (staffList.isEmpty()) {
            System.out.println("No Staff Records Found.");
            return;
        }
        for (Staff staff : staffList) {
            System.out.println(staff);
        }
    }

    // Admit Patient with Exception Handling
    public void admitPatient(Scanner sc) throws InvalidAdmissionException {
        System.out.println("\n===== Admit Patient =====");
        System.out.print("Enter Patient ID : ");
        String patientId = sc.next();

        // check if patient exists
        Patient patientFound = null;
        for (Patient patient : patients) {
            if (patient.getPatientId().equalsIgnoreCase(patientId)) {
                patientFound = patient;
                break;
            }
        }
        if (patientFound == null) {
            throw new InvalidAdmissionException("Patient Not Found.");
        }

        // continue with doctor check, ward check, etc...
    }


    // Discharge Patient with Exception Handling
    public void dischargePatient(Scanner sc) throws InvalidAdmissionException {
        System.out.println("\n===== Discharge Patient =====");
        System.out.print("Enter Patient ID : ");
        String patientId = sc.next();

        for (Admission admission : admissions) {
            if (admission.getPatientId().equalsIgnoreCase(patientId)
                    && admission.getStatus().equalsIgnoreCase("Admitted")) {
                admission.setStatus("Discharged");
                admission.setDischargeDate(LocalDate.now().toString());
                String ward = admission.getWard();
                wardBeds.put(ward, wardBeds.get(ward) + 1);
                System.out.println("\nPatient Discharged Successfully!");
                return;
            }
        }
        throw new InvalidAdmissionException("No Active Admission Found for Patient ID: " + patientId);
    }

    // Generate Report
    public void generateReport() {
        System.out.println("\n========== Hospital Report ==========");
        System.out.println("Total Patients      : " + patients.size());
        System.out.println("Total Staff         : " + staffList.size());
        System.out.println("Total Admissions    : " + admissions.size());
        System.out.println("\nAvailable Beds");
        for (String ward : wardBeds.keySet()) {
            System.out.println(ward + " : " + wardBeds.get(ward));
        }
        System.out.println("=====================================");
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
