package model;

/** Bank employee POJO (Module 1). */
public class Employee {
    private int employeeId;
    private String firstName;
    private String lastName;
    private String email;
    private String contactNumber;
    private String designation;   // Clerk / Manager / Accountant
    private double salary;
    private String password;
    private String confirmPassword;

    public Employee() { }

    public int getEmployeeId() { return employeeId; }
    public void setEmployeeId(int v) { this.employeeId = v; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String v) { this.firstName = v; }
    public String getLastName() { return lastName; }
    public void setLastName(String v) { this.lastName = v; }
    public String getEmail() { return email; }
    public void setEmail(String v) { this.email = v; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String v) { this.contactNumber = v; }
    public String getDesignation() { return designation; }
    public void setDesignation(String v) { this.designation = v; }
    public double getSalary() { return salary; }
    public void setSalary(double v) { this.salary = v; }
    public String getPassword() { return password; }
    public void setPassword(String v) { this.password = v; }
    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String v) { this.confirmPassword = v; }

    public String getFullName() {
        return (firstName == null ? "" : firstName) + " "
                + (lastName == null ? "" : lastName);
    }
}
