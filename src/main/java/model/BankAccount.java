package model;

/**
 * Module 7 - US003 base class for the account hierarchy.
 * Common interface: deposit, withdraw, balance inquiry.
 *
 * Made abstract so callers must instantiate a concrete sub-type
 * ({@link SavingsAccount} / {@link CheckingAccount}) - the requirement says
 * "appropriate object created" based on the supplied account type.
 */
public abstract class BankAccount {

    protected String accountNumber;
    protected String holderName;
    protected double balance;

    protected BankAccount(String accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }

    public abstract String getAccountType();

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException(
                "Deposit amount must be positive");
        balance += amount;
    }

    /** @throws InsufficientFundsException when withdrawal would overdraw. */
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) throw new IllegalArgumentException(
                "Withdrawal amount must be positive");
        if (amount > balance) throw new InsufficientFundsException(
                "Insufficient funds. Available balance: " + balance);
        balance -= amount;
    }

    /** Convenience used by {@code FundTransferServlet}. */
    public double balanceInquiry() { return balance; }

    /**
     * Factory that creates the right concrete sub-class based on a string
     * account type ("Savings" / "Checking" / "Current").
     */
    public static BankAccount of(String accountType, String accountNumber,
                                 String holderName, double openingBalance) {
        if (accountType == null) throw new IllegalArgumentException(
                "accountType is required");
        String t = accountType.trim().toLowerCase();
        if (t.startsWith("sav") || t.startsWith("salary"))
            return new SavingsAccount(accountNumber, holderName, openingBalance);
        if (t.startsWith("check") || t.startsWith("current") || t.startsWith("joint"))
            return new CheckingAccount(accountNumber, holderName, openingBalance);
        throw new IllegalArgumentException("Unsupported account type: " + accountType);
    }

    /** Domain exception used by Module 7 (US002 / US003). */
    public static class InsufficientFundsException extends Exception {
        public InsufficientFundsException(String msg) { super(msg); }
    }
}
