package ClassWork.Week2.Day7.LambdaFunctionalInterface.staticmethod.logging;

public class MainStaticMethod {
    public static void main(String[] args) {
        // Lambda for deposit transaction
        Transaction deposit = (amount) -> {
            System.out.println("Deposited " + amount);
            Transaction.log("Deposit of " + amount + " completed."); // Transaction is a function interface
        };

        // Lambda for withdraw transaction
        Transaction withdraw = (amount) -> {
            System.out.println("Withdrew " + amount);
            Transaction.log("Withdrawal of " + amount + " completed.");
        };

        // Perform transactions;
        deposit.execute(2000);
        withdraw.execute(1000);
    }
}
