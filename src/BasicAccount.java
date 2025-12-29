public class BasicAccount implements IAccount {

    private int accountNumber;
    private double balance;

    public BasicAccount(int accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    @Override
    public int getAccountNumber() {
        return accountNumber;
    }

    @Override
    public double getCurrentBalance() {
        return balance;
    }

    @Override
    public double deposit(double amount) {
        if (amount <= 0) return balance;
        balance += amount;
        return balance;
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= 0) return balance;
        if (amount > balance) return balance; // no overdraft
        balance -= amount;
        return balance;
    }
}
