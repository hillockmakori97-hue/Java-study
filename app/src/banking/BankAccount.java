package banking;

public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private Number balance;

    public BankAccount() {
        this.accountHolder="John-Doe";
        this.accountNumber="A00000";
        this.accountType="Standard";
        this.balance=00000;
    }


    public BankAccount(String accountNumber, String accountHolder, String accountType, Number Balance){

        setAccountNumber(accountNumber);
        setAccountType(accountType);
        setBalance(balance);
        setAccountHolder(accountHolder);
    }

    public String getaccountNumber(){
        return accountNumber;
    }
    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public Number getBalance() {
        return balance;
    }


   public   void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public  void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public  void setBalance(Number balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive.");
        }
        this.balance = this.balance.doubleValue() + amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be positive.");
        }
        if (amount > this.balance.doubleValue()) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        this.balance = this.balance.doubleValue() - amount;
    }

    public void displayAccountDetails() {
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.printf("Balance        : ", balance.doubleValue());
    }

}


