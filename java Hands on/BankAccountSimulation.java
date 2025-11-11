class BankAccount {
    private String name;
    private double balance;

    BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    void display() {
        System.out.println(name + "'s Balance: " + balance);
    }
}

public class BankAccountSimulation {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Mohanraj", 1000);
        acc.deposit(500);
        acc.withdraw(200);
        acc.display();
    }
}
