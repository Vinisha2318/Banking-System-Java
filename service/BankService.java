package service;

import java.util.ArrayList;
import java.util.List;
import model.Account;

public class BankService {

    private List<Account> accounts = new ArrayList<>();

    public Account createAccount(String name, double initialDeposit) {
        String id = "ACC" + (accounts.size() + 1);
        Account acc = new Account(id, name, initialDeposit);
        accounts.add(acc);
        return acc;
    }

    public Account findAccount(String id) {
        for (Account acc : accounts) {
            if (acc.getAccountId().equals(id)) {
                return acc;
            }
        }
        return null;
    }

    public boolean deposit(String id, double amount) {
        Account acc = findAccount(id);
        if (acc != null) {
            acc.deposit(amount);
            return true;
        }
        return false;
    }

    public boolean withdraw(String id, double amount) {
        Account acc = findAccount(id);
        if (acc != null) {
            return acc.withdraw(amount);
        }
        return false;
    }

    public void showAllAccounts() {
        for (Account acc : accounts) {
            System.out.println(acc);
        }
    }
}