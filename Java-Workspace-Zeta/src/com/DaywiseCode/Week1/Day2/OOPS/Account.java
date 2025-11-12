package ClassWork.Week1.Day2.OOPS;

public class Account {
    int accountNo;
    float balance;

    public Account(int accountNo,float balance){
        this.accountNo = accountNo;
        this.balance = balance;
    }

    public int getAccountNo(){
        return accountNo;
    }

    public float getBalance(){
        return balance;
    }

    public final void setBalance(float balance){
        this.balance = balance;
    }


}
