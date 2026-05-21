package model;

/** Savings account - earns interest, has a small minimum balance. */
public class SavingsAccount extends BankAccount {

    private static final double MIN_BALANCE = 500.0;
    private double interestRate = 0.04;   // 4% p.a.

    public SavingsAccount(String accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public String getAccountType() { return "Savings"; }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) throw new IllegalArgumentException(
                "Withdrawal amount must be positive");
        if (balance - amount < MIN_BALANCE)
            throw new InsufficientFundsException(
                    "Withdrawal would breach the savings min-balance of " + MIN_BALANCE);
        balance -= amount;
    }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double rate) { this.interestRate = rate; }
}
