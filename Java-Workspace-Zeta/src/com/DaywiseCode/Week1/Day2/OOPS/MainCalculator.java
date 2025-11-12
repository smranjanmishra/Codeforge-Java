package ClassWork.Week1.Day2.OOPS;

public class MainCalculator {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.add(2,3));
        System.out.println(calc.multiply(2,3));
        System.out.println(calc.subtract(6,2));
        System.out.println(calc.divide(6,2));
    }
}
