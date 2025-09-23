package ua.opnu;

public class BankAccount {
    double balance;
    double transactionFee = 0;

    void deposit(double amount) {
        if (amount < 0) {
            return;
        }
        this.balance = this.balance + amount;
    }

    public double getBalance() {
        return this.balance;
    }

    boolean withdraw(double amount) {
        if (amount <= 0 || amount >= this.balance) {
            return false;
        }

        double resultOfWriteOffMoney = (this.balance - amount) - this.transactionFee;
        if (resultOfWriteOffMoney < 0) {
            return false;
        }

        this.balance = resultOfWriteOffMoney;
        return true;
    }

    boolean transfer(BankAccount receiver, double amount) {
        if (amount <= 0 || amount >= this.balance) {
            return false;
        }

        this.balance = (this.balance - amount) - this.transactionFee;

        receiver.deposit(amount);
        return true;
    }
}
