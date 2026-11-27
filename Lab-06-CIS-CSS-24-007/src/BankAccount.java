
public class BankAccount {
    private String accountName;
    private double balance;

    public BankAccount(String accountName, double balance) {
        this.accountName = accountName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds. Withdrawal denied.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful: " + amount);
        }
    }

    public void displayAccount() {
        System.out.println("Account Name: " + accountName);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Isaac", 50000);

        System.out.println("INITIAL ACCOUNT");
        account.displayAccount();

        System.out.println("\nDEPOSIT");
        account.deposit(20000);
        account.displayAccount();

        System.out.println("\nWITHDRAWAL");
        account.withdraw(15000);
        account.displayAccount();

        System.out.println("\nATTEMPTED OVERDRAFT");
        account.withdraw(100000);
        account.displayAccount();
    }
}
