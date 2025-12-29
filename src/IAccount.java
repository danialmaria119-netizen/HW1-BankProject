public interface IAccount {

    int getAccountNumber();

    double getCurrentBalance();

    double deposit(double amount);

    double withdraw(double amount);
}
