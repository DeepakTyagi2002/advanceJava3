

class BankAccount {
    private String accountHolder;
    private double balance;

    // setter methods
    void setAccountHolder(String name) {
        accountHolder = name;
    }

    void setBalance(double bal) {
        balance = bal;
    }

    // getter methods
    String getAccountHolder() {
        return accountHolder;
    }

    double getBalance() {
        return balance;
    }
}

public class bankAccount  {
    public static void main(String[] args) {

        BankAccount acc = new BankAccount();

        acc.setAccountHolder("Rahul");
        acc.setBalance(5000);

        System.out.println("Account Holder: " + acc.getAccountHolder());
        System.out.println("Balance: " + acc.getBalance());
    }
}