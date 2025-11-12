package ClassWork.Week1.Day2.OOPS;

public class Calculator {

    public Calculator() {
        System.out.println("Constructor is called....");
    }

    // all the calculator methods
    public float add(float num1,float num2){
        return num1+num2;
    }

    public float multiply(float num1,float num2){
        return num1*num2;
    }

    public float subtract(float num1,float num2){
        return num1-num2;
    }

    public float divide(float num1,float num2){
        if(num2==0){
            System.out.println("Denominator Can't be zero ");
            return -1;
        }
        return num1/num2;
    }


}
