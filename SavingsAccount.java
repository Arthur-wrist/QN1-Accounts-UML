public class SavingsAccount extends Account {

    private double rate;

    public SavingsAccount(String accountNumber, double balance, double rate) {
        super(accountNumber, balance);
        this.rate = rate;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Withdrawal REFUSED: insufficient funds. "
                    + "Requested: " + amount + ", Available: " + balance);
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " | New Balance: " + balance);
        }
    }

    public void addInterest() {
        double interest = balance * (rate / 100.0);
        balance += interest;
        System.out.println("Interest added: " + String.format("%.2f", interest)
                + " at " + rate + "% | New Balance: " + String.format("%.2f", balance));
    }

    public double getRate() {
        return rate;
    }

    @Override
    public String generateStatement() {
        return "===== SAVINGS ACCOUNT STATEMENT =====\n"
             + "Account Number : " + accountNumber + "\n"
             + "Interest Rate  : " + rate + "%\n"
             + "Current Balance: UGX " + String.format("%,.2f", balance) + "\n"
             + "=====================================";
    }
}
