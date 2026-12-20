package project;

public class Admission {

    // Data Members
    private String admissionId;
    private String patientId;
    private String doctorId;
    private String ward;
    private String bedNumber;
    private String status;
    private String admissionDate;
    private String dischargeDate;

    // Constructor
    public Admission(String admissionId,
                     String patientId,
                     String doctorId,
                     String ward,
                     String bedNumber,
                     String status,
                     String admissionDate,
                     String dischargeDate) {

        this.admissionId = admissionId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.ward = ward;
        this.bedNumber = bedNumber;
        this.status = status;
        this.admissionDate = admissionDate;
        this.dischargeDate = dischargeDate;
    }

    // Getters
    public String getAdmissionId() {
        return admissionId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getWard() {
        return ward;
    }

    public String getBedNumber() {
        return bedNumber;
    }

    public String getStatus() {
        return status;
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    public String getDischargeDate() {
        return dischargeDate;
    }

    // Setters
    public void setStatus(String status) {
        this.status = status;
    }

    public void setDischargeDate(String dischargeDate) {
        this.dischargeDate = dischargeDate;
    }

    // Display Admission Details
    @Override
    public String toString() {

        return "---------------------------------\n" +
               "Admission ID  : " + admissionId +
               "\nPatient ID    : " + patientId +
               "\nDoctor ID     : " + doctorId +
               "\nWard          : " + ward +
               "\nBed Number    : " + bedNumber +
               "\nStatus        : " + status +
               "\nAdmission Date: " + admissionDate +
               "\nDischarge Date: " + dischargeDate +
               "\n---------------------------------";
    }
}