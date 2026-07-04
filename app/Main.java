package app;

import service.BankService;
import model.Account;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        BankService bank = new BankService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View All Accounts");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Deposit: ");
                    double amt = sc.nextDouble();

                    Account acc = bank.createAccount(name, amt);
                    System.out.println("Account Created: " + acc.getAccountId());
                    break;

                case 2:
                    System.out.print("Enter Account ID: ");
                    String depId = sc.next();
                    System.out.print("Enter Amount: ");
                    double depAmt = sc.nextDouble();

                    if (bank.deposit(depId, depAmt))
                        System.out.println("Deposit Successful");
                    else
                        System.out.println("Account Not Found");
                    break;

                case 3:
                    System.out.print("Enter Account ID: ");
                    String wId = sc.next();
                    System.out.print("Enter Amount: ");
                    double wAmt = sc.nextDouble();

                    if (bank.withdraw(wId, wAmt))
                        System.out.println("Withdraw Successful");
                    else
                        System.out.println("Insufficient Balance / Invalid Account");
                    break;

                case 4:
                    bank.showAllAccounts();
                    break;

                case 5:
                    System.out.println("Thank you for using Banking System");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}