class BankAccount {
    private String holderName;
    private String accountNumber;
    private double balance;

    public void setValues(String holderName, String accountNumber, double balance) {
        this.holderName = holderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void showAccountInfo() {
        System.out.println("Holder Name: " + holderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

public class BankAccountDemo {
    public static void main(String[] args) {

        BankAccount acc = new BankAccount();

        acc.setValues("Junayet", "123456789", 5000);
        acc.showAccountInfo();
    }
}