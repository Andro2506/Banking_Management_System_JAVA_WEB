package model;

/** Transaction POJO (Module 3). */
public class Transaction {
    private int transactionId;
    private String customerSsnId;
    private String customerName;
    private String accountNumber;
    private String ifscCode;
    private double accountBalance;
    private String aadharCardNo;
    private String panCardNo;
    private String date;
    private String contactNumber;
    private String modeOfTransaction;     // Cash / Online / Cheque / NEFT ...
    private double amountOfTransaction;
    private String creditDebit;           // Credit / Debit

    public Transaction() { }

    public int getTransactionId() { return transactionId; }
    public void setTransactionId(int v) { this.transactionId = v; }
    public String getCustomerSsnId() { return customerSsnId; }
    public void setCustomerSsnId(String v) { this.customerSsnId = v; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String v) { this.customerName = v; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String v) { this.accountNumber = v; }
    public String getIfscCode() { return ifscCode; }
    public void setIfscCode(String v) { this.ifscCode = v; }
    public double getAccountBalance() { return accountBalance; }
    public void setAccountBalance(double v) { this.accountBalance = v; }
    public String getAadharCardNo() { return aadharCardNo; }
    public void setAadharCardNo(String v) { this.aadharCardNo = v; }
    public String getPanCardNo() { return panCardNo; }
    public void setPanCardNo(String v) { this.panCardNo = v; }
    public String getDate() { return date; }
    public void setDate(String v) { this.date = v; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String v) { this.contactNumber = v; }
    public String getModeOfTransaction() { return modeOfTransaction; }
    public void setModeOfTransaction(String v) { this.modeOfTransaction = v; }
    public double getAmountOfTransaction() { return amountOfTransaction; }
    public void setAmountOfTransaction(double v) { this.amountOfTransaction = v; }
    public String getCreditDebit() { return creditDebit; }
    public void setCreditDebit(String v) { this.creditDebit = v; }
}
