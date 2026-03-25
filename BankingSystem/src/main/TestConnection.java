package main;

import java.util.Scanner;
import dao.AccountDAO;
import model.Account;

public class TestConnection {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AccountDAO dao = new AccountDAO();

        while (true) {

            System.out.println("\n--- BANK OPERATION PANEL ---");
            System.out.println("1. Insert Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Update Name");
            System.out.println("4. Delete Account");
            System.out.println("5. Deposit");
            System.out.println("6. Withdraw");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Balance: ");
                    double balance = sc.nextDouble();

                    dao.createAccount(new Account(name, balance));
                    break;

                case 2:
                    dao.getAllAccounts();
                    break;

                case 3:
                    System.out.print("Enter Account ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    dao.updateAccount(id, newName);
                    break;

                case 4:
                    System.out.print("Enter Account ID: ");
                    int delId = sc.nextInt();

                    dao.deleteAccount(delId);
                    break;

                case 5:
                    System.out.print("Enter Account ID: ");
                    int depId = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double amt = sc.nextDouble();

                    dao.deposit(depId, amt);
                    break;

                case 6:
                    System.out.print("Enter Account ID: ");
                    int widId = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double wamt = sc.nextDouble();

                    dao.withdraw(widId, wamt);
                    break;

                case 7:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}