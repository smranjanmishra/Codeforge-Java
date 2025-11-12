package ClassWork.Week1.Day2.OOPS;

public class Customer {
    //instance variables
    private int id;
    private String name;
    float billAmount ; // package scope
    static final int tollFreeNumber = 18999999; // belongs to class not to objects

    public Customer(int id, float billAmount, String name) {
        this.id = id;
        this.billAmount = billAmount;
        this.name = name;
    }

    public void showDetails(){
        System.out.println(id + " " + name + " " + billAmount);
    }

}
