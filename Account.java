public abstract class Account implements Statement {

    protected String accountNumber;
    protected double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + " | New Balance: " + balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public abstract void withdraw(double amount);

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String generateStatement() {
        return "===== ACCOUNT STATEMENT =====\n"
             + "Account Number : " + accountNumber + "\n"
             + "Current Balance: UGX " + String.format("%,.2f", balance) + "\n"
             + "==============================";
    }

    @Override
    public String toString() {
        return "Account{" + accountNumber + ", balance=" + balance + "}";
    }
}
