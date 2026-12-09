package banking;

public class Main {
    public static void main(String[] args) {
        // 1. Creating objects using constructors (default and parameterised)
        BankAccount acc1 = new BankAccount("ACC-101", "Amina Ochieng", "Savings", 5000.0);
        BankAccount acc2 = new BankAccount();

        // 2. Accessing account information using getters
        System.out.println("Initial acc1 holder: " + acc1.getAccountHolder());
        System.out.println("Initial acc2 number: " + acc2.getaccountNumber());

        // 3. Modifying appropriate attributes using setters
        acc2.setAccountNumber("ACC-102");
        acc2.setAccountHolder("Brian Kiprop");
        acc2.setAccountType("Current");

        // 4. Depositing money
        acc1.deposit(1500);
        acc2.deposit(4000);

        // 5. Withdrawing money
        acc1.withdraw(2000.0);
        acc2.withdraw(1200.0);

        // 6. Handling invalid transactions
        try {
            acc1.withdraw(999999.0); // Exceeds balance
        } catch (IllegalArgumentException e) {
            System.out.println("Handled invalid withdrawal: " + e.getMessage());
        }

        try {
            acc2.deposit(-500.0); // Non-positive deposit
        } catch (IllegalArgumentException e) {
            System.out.println("Handled invalid deposit: " + e.getMessage());
        }

        // Display final details
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();
    }
}