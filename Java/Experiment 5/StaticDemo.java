class BankAccount {
    static String bankName = "DBBL";

    String accountHolder;

    BankAccount(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    void display() {
        System.out.println("Bank: " + bankName);
        System.out.println("Account Holder: " + accountHolder);
    }
}

public class StaticDemo {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount("Junayet");
        a1.display();
    }
}