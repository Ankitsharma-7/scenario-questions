class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    void deposit(double amount) {
        balance += amount;
        System.out.println(holderName + " deposited: " + amount);
    }

    void withdraw(double amount) {
        if(amount <= balance) {
            balance -= amount;
            System.out.println(holderName + " withdraw: " + amount);
        } else {
            System.out.println(holderName + " has insufficient balance!");
        }
    }

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Current Balance: " + balance);
    }
}

public class bank7 {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount();
        acc1.accountNumber = 101;
        acc1.holderName = "laxit";
        acc1.balance = 5000;

        BankAccount acc2 = new BankAccount();
        acc2.accountNumber = 102;
        acc2.holderName = "Aryan";
        acc2.balance = 8000;

        acc1.deposit(2000);
        acc1.withdraw(3000);

        acc2.deposit(1500);
        acc2.withdraw(10000);

        System.out.println("\nFinal Account Details:");
        acc1.displayBalance();
        System.out.println();
        acc2.displayBalance();
    }
}