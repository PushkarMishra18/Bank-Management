package bankingapp.service;

import bankingapp.model.BankAccount;

public class BankService {
    private BankAccount[] accounts;
    private int count;

    public BankService(int size) {
        accounts = new BankAccount[size];
        count = 0;
    }

    public void createAccount(int accNo, String name, double balance) {
        if (count == accounts.length) {
            System.out.println("No more accounts can be created.");
            return;
        }

        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccountNumber() == accNo) {
                System.out.println("Account number already exists.");
                return;
            }
        }

        accounts[count] = new BankAccount(accNo, name, balance);
        count++;
        System.out.println("Account created successfully.");
    }

    public BankAccount findAccount(int accNo) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccountNumber() == accNo)
                return accounts[i];
        }
        return null;
    }

    public void depositMoney(int accNo, double amount) {
        BankAccount acc = findAccount(accNo);
        if (acc != null) {
            acc.deposit(amount);
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Account not found.");
        }
    }

    public void withdrawMoney(int accNo, double amount) {
        BankAccount acc = findAccount(accNo);
        if (acc != null) {
            acc.withdraw(amount);
            System.out.println("Withdrawal process completed.");
        } else {
            System.out.println("Account not found.");
        }
    }

    public void viewAccount(int accNo) {
        BankAccount acc = findAccount(accNo);
        if (acc != null)
            acc.display();
        else
            System.out.println("Account not found.");
    }

    public void viewAllAccounts() {
        if (count == 0)
            System.out.println("No accounts available.");
        else
            for (int i = 0; i < count; i++)
                accounts[i].display();
    }
}
