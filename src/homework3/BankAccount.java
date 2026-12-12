package homework3;

public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount() {
    }

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        this.balance = balance + amount;
    }
    public void withdraw(double amount) {
        this.balance = balance - amount;
    }
    public void displayBalance() {
        System.out.println("Balance: " + this.balance + " USD");

    }
}
