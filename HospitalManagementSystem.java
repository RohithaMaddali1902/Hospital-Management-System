package project;

import java.util.Scanner;

public class HospitalManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HospitalManager hm = new HospitalManager();

        int choice;

        do {
            System.out.println("\n========== HOSPITAL MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Add Staff");
            System.out.println("5. View Staff");
            System.out.println("6. Admit Patient");
            System.out.println("7. Discharge Patient");
            System.out.println("8. Generate Report");
            System.out.println("9. Save Data");
            System.out.println("10. Load Data");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    hm.addPatient(sc);
                    break;
                case 2:
                    hm.viewPatients();
                    break;
                case 3:
                    hm.searchPatient(sc);
                    break;
                case 4:
                    hm.addStaff(sc);
                    break;
                case 5:
                    hm.viewStaff();
                    break;
                case 6:
                	try {
                        hm.admitPatient(sc);
                    } catch (InvalidAdmissionException e) {
                        e.printStackTrace(); 
                    }
                    break;
                case 7:
                    try {
                        hm.dischargePatient(sc);
                    } catch (InvalidAdmissionException e) {
                        System.out.println("Discharge failed: " + e.getMessage());
                    }
                    break;
                case 8:
                    hm.generateReport();
                    break;
                case 9:
                    hm.saveData();
                    break;
                case 10:
                    hm.loadData();
                    break;
                case 0:
                    System.out.println("Exiting System...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
