package Main;

import java.util.Random;
import java.util.Scanner;

import Exception.InsufficientBalanceException;
import Model.AccountTypeZ;
import Model.AccountZ;
import Service.AccountFactoryZ;
import Service.BankZ;

public class BankManagement {
    public static void main(String[] args) {
        BankZ bank = BankZ.getInstance();
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Welcome to VirtualBank ===");

        while (true) {
            System.out.println("\n1. Create Account\n2. Deposit\n3. Withdraw\n4. View All Accounts\n5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            try {
                switch (ch) {
                    case 1 -> {
                        System.out.print("Enter Name: ");
                        String name = sc.next();
                        System.out.print("Initial Balance: ");
                        double bal = sc.nextDouble();
                        System.out.print("Type (1-Savings / 2-Current): ");
                        int type = sc.nextInt();

                        AccountZ acc = AccountFactoryZ.createAccount(
                            type == 1 ? AccountTypeZ.SAVINGS : AccountTypeZ.CURRENT,
                            new Random().nextInt(10000),
                            name,
                            bal
                        );
                        bank.addAccount(acc);
                        System.out.println("Account Created: " + acc);
                    }

                    case 2 -> {
                        System.out.print("Enter Account Number: ");
                        int accNo = sc.nextInt();
                        System.out.print("Enter Deposit Amount: ");
                        double amt = sc.nextDouble();
                        bank.deposit(accNo, amt);
                    }

                    case 3 -> {
                        System.out.print("Enter Account Number: ");
                        int accNo = sc.nextInt();
                        System.out.print("Enter Withdrawal Amount: ");
                        double amt = sc.nextDouble();
                        bank.withdraw(accNo, amt);
                    }

                    case 4 -> bank.getAllAccounts().forEach(System.out::println);

                    case 5 -> {
                        System.out.println("Goodbye!");
                        System.exit(0);
                    }

                    default -> System.out.println("Invalid choice!");
                }
            } catch (InsufficientBalanceException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e);
            }
        }
    }
}
