package it.unibo.encapsulation.interfaces;

public class StrictBankAccount implements BankAccount{

    private final int id;
    private double balance;
    private int transactions;
    private static double ATM_TRANSACTION_FEE = 1;

    public StrictBankAccount(final int id, final double balance) {
        this.id = id;
        this.balance = balance;
    }

    @Override
    public void chargeManagementFees(int id) {
        this.balance = this.balance - (5 + (0.1 * getTransactionsCount()));
    }

    @Override
    public void deposit(int id, double amount) {
        if (this.id == id) {
            this.balance += amount;
            this.transactions++;
        }
    }

    public int getId() {
        return this.id;
    }


    @Override
    public void depositFromATM(int id, double amount) {
        if (this.id == id) {
            this.balance += amount;
            this.balance -= ATM_TRANSACTION_FEE;
            this.transactions++;
        }
    }

    @Override
    public double getBalance() {
        return this.balance;
    }

    @Override
    public int getTransactionsCount() {
        return this.transactions;
    }

    @Override
    public void withdraw(int id, double amount) {
        if (this.id == id && this.balance >= amount) {
            this.balance -= amount;
            this.transactions++;
        }
    }

    @Override
    public void withdrawFromATM(int id, double amount) {
        if (this.id == id && this.balance >= amount) {
            this.balance -= amount;
            this.balance -= ATM_TRANSACTION_FEE;
            this.transactions++;
        }
    }
}
