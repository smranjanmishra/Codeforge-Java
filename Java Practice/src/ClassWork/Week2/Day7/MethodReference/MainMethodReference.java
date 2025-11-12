package ClassWork.Week2.Day7.MethodReference;

public class MainMethodReference {
    public static void main(String[] args) {

        BankAccount account = new BankAccount("Aadhvik", 5000);

        // 1. ClassName::staticMethod
        Runnable greet = BankAccount::bankGreeting;
        greet.run();

        // 2. objectRef::instanceMethod
        Runnable depositAction = account::deposit;
        depositAction.run();

        Runnable withdrawAction = account::withdraw;
        withdrawAction.run();

        // 3. Instance method reference for displaying account holder name
        Printer printName = account::printAccountHolder; // instance method reference
        printName.print();

        // 4. ClassName::new(constructor reference)
        AccountCreator creator = BankAccount::new;
        BankAccount ashlesha = creator.create("Ashlesha", 3000);
        ashlesha.deposit();
        ashlesha.withdraw();
    }
}
