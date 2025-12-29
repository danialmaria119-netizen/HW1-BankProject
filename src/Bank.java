import java.util.ArrayList;

public class Bank {

    private ArrayList<IAccount> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public void addAccount(IAccount account) {
        accounts.add(account);
    }

    public int getNumberOfAccounts() {
        return accounts.size();
    }
}
