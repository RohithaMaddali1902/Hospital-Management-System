package project;

public class Staff {

    // Data Members
    private String staffId;
    private String name;
    private String role;
    private String department;
    private String phone;

    // Constructor
    public Staff(String staffId, String name, String role,
                 String department, String phone) {

        this.staffId = staffId;
        this.name = name;
        this.role = role;
        this.department = department;
        this.phone = phone;
    }

    // Getters
    public String getStaffId() {
        return staffId;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getDepartment() {
        return department;
    }

    public String getPhone() {
        return phone;
    }

    // Setters
    public void setRole(String role) {
        this.role = role;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Display Staff Details
    @Override
    public String toString() {

        return "---------------------------------\n" +
               "Staff ID   : " + staffId +
               "\nName       : " + name +
               "\nRole       : " + role +
               "\nDepartment : " + department +
               "\nPhone      : " + phone +
               "\n---------------------------------";
    }
}