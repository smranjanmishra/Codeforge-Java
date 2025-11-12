package ClassWork.Week3.Day11.SolidPrinciples.lsp;

public class DepositService {

    public DepositService(DepositAccount savingsAccount) {
        System.out.println("Account has created..!");
    }

    public void processInitialDeposit(DepositAccount account, double amount) {
        account.deposit(amount);
    }
}
