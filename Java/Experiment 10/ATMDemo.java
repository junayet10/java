interface ATMService {

    void withdraw(double amount);

    void deposit(double amount);

    void checkBalance();
}

class DBBL implements ATMService {

    double balance = 10000;

    public void withdraw(double amount) {
        balance -= amount;
        System.out.println("Withdraw: " + amount);
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposit: " + amount);
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
}

public class ATMDemo {
    public static void main(String[] args) {

        DBBL atm = new DBBL();

        atm.deposit(2000);
        atm.withdraw(1000);
        atm.checkBalance();
    }
}