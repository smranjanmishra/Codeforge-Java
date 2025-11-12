package ClassWork.Week1.Day2.OOPS;

public class SavingAccount extends BankAccount {
    public SavingAccount(int accountNumber, double balance) {
        // mandatory to pass the parameters to its super class
        super(accountNumber, balance);
    }

    private double interestRate;

    public SavingAccount(int accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
    }

    public void addInterest() {
        double interest = getBalance() * interestRate / 100;
        deposit(interest); //reuse super class method
        System.out.println("Interest of " + interest + " added");
    }
}
