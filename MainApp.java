package bankingapp.main;

import java.util.Scanner;
import bankingapp.service.BankService;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of accounts you want to manage: ");
        int n = sc.nextInt();
        BankService service = new BankService(n);

        while (true) {
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. View Account Details");
            System.out.println("5. View All Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();
                    service.createAccount(accNo, name, bal);
                    break;
                case 2:
                    System.out.print("Enter Account Number: ");
                    int depAcc = sc.nextInt();
                    System.out.print("Enter Amount to Deposit: ");
                    double depAmt = sc.nextDouble();
                    service.depositMoney(depAcc, depAmt);
                    break;
                case 3:
                    System.out.print("Enter Account Number: ");
                    int witAcc = sc.nextInt();
                    System.out.print("Enter Amount to Withdraw: ");
                    double witAmt = sc.nextDouble();
                    service.withdrawMoney(witAcc, witAmt);
                    break;
                case 4:
                    System.out.print("Enter Account Number: ");
                    int viewAcc = sc.nextInt();
                    service.viewAccount(viewAcc);
                    break;
                case 5:
                    service.viewAllAccounts();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
