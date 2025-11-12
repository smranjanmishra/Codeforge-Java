public class Main {
    public static void main(String[] args) {
        // Account details
        String bankName = "HDFC";
        String customerName = "Alice";
        double balance = 1234.56;
        String accountNumber = "123456789";
        boolean isActive = true;

        System.out.println("Bank : " + bankName);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Available Balance : " + balance);
        System.out.println(isActive ? "Account is Active" : "Account is not active");

        double deposit = 2500;
        double withdrawal = 500;
        double interestRate = 0.05;

        //Arithmetic operations
        balance += deposit;
        balance -= withdrawal;
        //calculate interest using multiplication
        double interest = balance * interestRate;

        //Relational & logical operations
         boolean eligibleForLoan = balance > 5000 && interest > 200;

        System.out.println("updated balance : " + balance);
        System.out.println("Interest Earned : "+ interest);
        System.out.println("Loan Eligibility : " + eligibleForLoan);


    }
}