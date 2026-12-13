public class BankAccount {

    private int accountNumber;
    private double balance;

    // Constructor
    public BankAccount(int accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    // Accessor method
    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {
        balance += amount;
    }

    // Withdrawal method
    public void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount > balance) {
            throw new week6assitask2InsufficientBalanceException(
                "Withdrawal failed: Requested amount exceeds available balance."
            );
        } else {
            balance -= amount;
            System.out.println("Updated balance: " + balance);
        }
    }
}