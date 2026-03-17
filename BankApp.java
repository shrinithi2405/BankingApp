import java.util.*;
class Account {
    protected String accountHolder;
    protected double balance;

    Account(String name, double balance) {
        this.accountHolder = name;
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
            System.out.println("Insufficient Balance!");
        }
    }

    void display() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}


class SavingsAccount extends Account {

    // Constructor
    SavingsAccount(String name, double balance) {
        super(name, balance);
    }
    @Override
    void withdraw(double amount) {
        if (amount > 10000) {
            System.out.println("Withdrawal limit exceeded!");
        } else {
            super.withdraw(amount);
        }
    }
}

public class BankApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        ArrayList<String> names = new ArrayList<>();

        System.out.print("Enter number of account holders: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name: ");
            String name = sc.nextLine();

            // String operation example
            name = name.trim().toUpperCase();

            names.add(name);
        }

        System.out.println("\nStored Account Holders:");
        for (String name : names) {
            System.out.println(name);
        }

      
        System.out.print("\nEnter account holder name: ");
        String accName = sc.nextLine();

        System.out.print("Enter initial balance: ");
        double bal = sc.nextDouble();

        SavingsAccount acc = new SavingsAccount(accName, bal);

        System.out.print("Enter deposit amount: ");
        double dep = sc.nextDouble();
        acc.deposit(dep);

        System.out.print("Enter withdraw amount: ");
        double wd = sc.nextDouble();
        acc.withdraw(wd);

        System.out.println("\nFinal Details:");
        acc.display();

        sc.close();
    }
}    