package ua.opnu;

public class BankAccount {
    String name;
    double balance;
    double transactionFee = 0;

    void deposit(double amount) {
        if (amount < 0) { return; }
        this.balance = this.balance + amount;
    }

    public double getBalance() {
        return this.balance;
    }

    boolean withdraw(double amount) {
        if (amount <= 0 || amount >= this.balance) { return false; };
        double result = (this.balance - amount) - this.transactionFee;

        if (result < 0) { return false; };

        this.balance = result;
        return true;
    }

    boolean transfer(BankAccount receiver, double amount) {
        if (amount <= 0 || amount >= this.balance) { return false; };

        this.balance = (this.balance - amount) - this.transactionFee;

        receiver.deposit(amount);
        return true;
    }
}