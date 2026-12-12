package homework3;

public class Main {
    public static void main(String[] args) {
        BankAccount hesab1 = new BankAccount("Musa", 750.00 );
        BankAccount hesab2 = new BankAccount("Suleyman", 900.00 );

        hesab1.displayBalance();

        hesab1.deposit( 200);

        hesab1.displayBalance();

        hesab2.withdraw(100);
        hesab2.displayBalance();
    }

}
