package ClassWork.Week1.Day2.OOPS;

public class MainCustomer {
    public static void main(String[] args) {
        Customer cust1 = new Customer(1,345,"Alice");
        cust1.showDetails();
        System.out.println(Customer.tollFreeNumber);
        System.out.println(cust1.billAmount);
    }
}
