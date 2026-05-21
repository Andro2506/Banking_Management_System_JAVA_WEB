package model;

/** Loan POJO (Module 4). */
public class Loan {
    private int loanId;
    private String customerSsnId;
    private double loanAmount;
    private int lengthOfLoanDuration;     // months
    private String loanType;              // Home / Auto / Personal / Education

    public Loan() { }

    public int getLoanId() { return loanId; }
    public void setLoanId(int v) { this.loanId = v; }
    public String getCustomerSsnId() { return customerSsnId; }
    public void setCustomerSsnId(String v) { this.customerSsnId = v; }
    public double getLoanAmount() { return loanAmount; }
    public void setLoanAmount(double v) { this.loanAmount = v; }
    public int getLengthOfLoanDuration() { return lengthOfLoanDuration; }
    public void setLengthOfLoanDuration(int v) { this.lengthOfLoanDuration = v; }
    public String getLoanType() { return loanType; }
    public void setLoanType(String v) { this.loanType = v; }
}
