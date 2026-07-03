public class CurrentAccount extends Account {

    private double overdraftLimit;

    public CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if ((balance - amount) < -overdraftLimit) {
            System.out.println("Withdrawal REFUSED: exceeds overdraft limit. "
                    + "Requested: " + amount + ", Available (incl. overdraft): "
                    + (balance + overdraftLimit));
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " | New Balance: " + balance);
        }
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override
    public String generateStatement() {
        return "===== CURRENT ACCOUNT STATEMENT =====\n"
             + "Account Number  : " + accountNumber + "\n"
             + "Overdraft Limit : UGX " + String.format("%,.2f", overdraftLimit) + "\n"
             + "Current Balance : UGX " + String.format("%,.2f", balance) + "\n"
             + "=====================================";
    }
}
