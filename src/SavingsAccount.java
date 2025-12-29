public class SavingsAccount implements IAccount {

    private int accountNumber;
    private double balance;
    private double interestRate; // לדוגמה: 0.02 = 2%

    public SavingsAccount(int accountNumber, double interestRate) {
        this.accountNumber = accountNumber;
        this.interestRate = interestRate;
        this.balance = 0.0;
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
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= 0) return 0.0;
        if (amount > balance) return 0.0; // אין מינוס בחיסכון

        balance -= amount;
        return amount;
    }

    // פונקציה להוספת ריבית
    public void addInterest() {
        balance += balance * interestRate;
    }
}
