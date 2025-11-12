package ClassWork.Week3.Day11.SolidPrinciples.lsp;

public class SavingsAccount implements DepositAccount, WithdrawableAccount {

    public void deposit(double amount) {
        System.out.println("Deposited: " + amount);
    }

    @Override
    public void withdraw(double amount) {
        System.out.println("Withdrew: " + amount);
    }
}
