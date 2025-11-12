package ClassWork.Week3.Day11.SolidPrinciples.lsp;

public class FixedDepositAccount implements DepositAccount {
    @Override
    public void deposit(double amount) {
        System.out.println("Deposited in FD Account: " + amount);
    }
}
