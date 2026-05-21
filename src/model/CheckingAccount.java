package model;

/** Checking / current account - allows a small overdraft. */
public class CheckingAccount extends BankAccount {

    private double overdraftLimit = 0.0;

    public CheckingAccount(String accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public String getAccountType() { return "Checking"; }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) throw new IllegalArgumentException(
                "Withdrawal amount must be positive");
        if (amount > balance + overdraftLimit)
            throw new InsufficientFundsException(
                    "Insufficient funds (incl. overdraft limit " + overdraftLimit + ")");
        balance -= amount;
    }

    public double getOverdraftLimit() { return overdraftLimit; }
    public void setOverdraftLimit(double v) { this.overdraftLimit = v; }
}
