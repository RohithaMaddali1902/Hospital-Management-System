package project;

public class Patient {

    // Data Members
    private String patientId;
    private String name;
    private int age;
    private String gender;
    private String disease;
    private String phone;

    // Constructor
    public Patient(String patientId, String name, int age,
                   String gender, String disease, String phone) {

        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.disease = disease;
        this.phone = phone;
    }

    // Getters
    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getDisease() {
        return disease;
    }

    public String getPhone() {
        return phone;
    }

    // Setters
    public void setDisease(String disease) {
        this.disease = disease;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Display Patient Details
    @Override
    public String toString() {

        return "---------------------------------\n" +
               "Patient ID : " + patientId +
               "\nName       : " + name +
               "\nAge        : " + age +
               "\nGender     : " + gender +
               "\nDisease    : " + disease +
               "\nPhone      : " + phone +
               "\n---------------------------------";
    }
}