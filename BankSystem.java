import java.util.ArrayList;
import java.util.Scanner;

public class BankSystem {

    static ArrayList<Account> accounts = new ArrayList<>();
    static int nextId = 1;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- SIMPLE BANK SYSTEM ---");
            System.out.println("1. Create an Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show Account Details");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1 -> createAccount(sc);
                case 2 -> deposit(sc);
                case 3 -> withdraw(sc);
                case 4 -> showDetails(sc);
                case 0 -> {
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void createAccount(Scanner sc) {
        System.out.print("Enter Owner Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Deposit: ");
        double amount = sc.nextDouble();

        Account acc = new Account(nextId++, name, amount);
        accounts.add(acc);

        System.out.println("Account created! ID = " + acc.getId());
    }

    static Account find(int id) {
        for (Account a : accounts) {
            if (a.getId() == id) {
                return a;
            }
        }
        return null;
    }

    static void deposit(Scanner sc) {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        Account acc = find(id);
        if (acc == null) {
            System.out.println("Not found!");
            return;
        }

        System.out.print("Deposit amount: ");
        double amt = sc.nextDouble();
        acc.deposit(amt);

        System.out.println("Deposited... New Balance = " + acc.getBalance());
    }

    static void withdraw(Scanner sc) {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        Account acc = find(id);
        if (acc == null) {
            System.out.println("Not found!");
            return;
        }

        System.out.print("Withdraw amount: ");
        double amt = sc.nextDouble();

        if (acc.withdraw(amt)) {
            System.out.println("Withdraw successful. New balance = " + acc.getBalance());
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    static void showDetails(Scanner sc) {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        Account acc = find(id);
        if (acc == null) {
            System.out.println("Not found!");
            return;
        }

        acc.printDetails();
    }
}
