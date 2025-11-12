package ClassWork.Week2.Day7.MethodReference;

@FunctionalInterface
public interface AccountCreator {
    BankAccount create(String name, double balance);
}
