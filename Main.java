public class Main {
    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║   QN1 — Accounts UML Implementation Demo   ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");

        SavingsAccount savings = new SavingsAccount("SAV-1001", 500000, 5.0);
        CurrentAccount current = new CurrentAccount("CUR-2001", 300000, 200000);

        System.out.println("── Deposits ──");
        savings.deposit(100000);
        current.deposit(50000);

        System.out.println("\n── Withdrawals ──");
        savings.withdraw(200000);
        savings.withdraw(999999999);

        current.withdraw(400000);
        current.withdraw(999999999);

        System.out.println("\n── Interest ──");
        savings.addInterest();

        System.out.println("\n── Statements ──");
        System.out.println(savings.generateStatement());
        System.out.println();
        System.out.println(current.generateStatement());

        System.out.println("\n── Customer & Total Worth ──");
        Customer customer = new Customer("Bazigu Alex", "CUST-001");
        customer.addAccount(savings);
        customer.addAccount(current);

        System.out.println(customer);
        for (Account acc : customer.getAccounts()) {
            System.out.println("  → " + acc.getAccountNumber()
                    + " | Balance: UGX " + String.format("%,.2f", acc.getBalance()));
        }
        System.out.println("Total Worth: UGX " + String.format("%,.2f", customer.totalWorth()));

        System.out.println("\n══════════════════════════════════════════════════");
        System.out.println("Part (a) — Relationships in the UML diagram:");
        System.out.println("══════════════════════════════════════════════════");
        System.out.println("1. Realisation (implements): Account implements Statement");
        System.out.println("2. Generalisation (extends): SavingsAccount extends Account");
        System.out.println("3. Generalisation (extends): CurrentAccount extends Account");
        System.out.println("4. Aggregation: Customer aggregates Account (has-a)");
        System.out.println("   Multiplicity: 1..* — a Customer has one or more Accounts.");
        System.out.println("   Meaning: every customer must have at least one account,");
        System.out.println("   but may have many. An account can exist independently of");
        System.out.println("   the customer (aggregation, not composition).");
    }
}
