package model;

/** Customer POJO (Module 2 / 6). */
public class Customer {
    private String customerSsnId;
    private String firstName;
    private String lastName;
    private String email;
    private String dateOfBirth;
    private String address;
    private String contactNumber;
    private String aadharNumber;
    private String panNumber;
    private String accountNumber;
    private String accountType;     // Current / Savings / Salary / Joint
    private double accountBalance;
    private String ifscCode;
    private String gender;          // M / F
    private String maritalStatus;
    private String occupation;
    private String employerName;
    private String employerAddress;
    private String username;
    private String password;

    public Customer() { }

    public String getCustomerSsnId() { return customerSsnId; }
    public void setCustomerSsnId(String v) { this.customerSsnId = v; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String v) { this.firstName = v; }
    public String getLastName() { return lastName; }
    public void setLastName(String v) { this.lastName = v; }
    public String getEmail() { return email; }
    public void setEmail(String v) { this.email = v; }
    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String v) { this.dateOfBirth = v; }
    public String getAddress() { return address; }
    public void setAddress(String v) { this.address = v; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String v) { this.contactNumber = v; }
    public String getAadharNumber() { return aadharNumber; }
    public void setAadharNumber(String v) { this.aadharNumber = v; }
    public String getPanNumber() { return panNumber; }
    public void setPanNumber(String v) { this.panNumber = v; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String v) { this.accountNumber = v; }
    public String getAccountType() { return accountType; }
    public void setAccountType(String v) { this.accountType = v; }
    public double getAccountBalance() { return accountBalance; }
    public void setAccountBalance(double v) { this.accountBalance = v; }
    public String getIfscCode() { return ifscCode; }
    public void setIfscCode(String v) { this.ifscCode = v; }
    public String getGender() { return gender; }
    public void setGender(String v) { this.gender = v; }
    public String getMaritalStatus() { return maritalStatus; }
    public void setMaritalStatus(String v) { this.maritalStatus = v; }
    public String getOccupation() { return occupation; }
    public void setOccupation(String v) { this.occupation = v; }
    public String getEmployerName() { return employerName; }
    public void setEmployerName(String v) { this.employerName = v; }
    public String getEmployerAddress() { return employerAddress; }
    public void setEmployerAddress(String v) { this.employerAddress = v; }
    public String getUsername() { return username; }
    public void setUsername(String v) { this.username = v; }
    public String getPassword() { return password; }
    public void setPassword(String v) { this.password = v; }

    public String getFullName() {
        return (firstName == null ? "" : firstName) + " "
                + (lastName == null ? "" : lastName);
    }
}
