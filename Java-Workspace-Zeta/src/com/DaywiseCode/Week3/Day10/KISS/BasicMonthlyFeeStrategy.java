package com.DaywiseCode.Week3.Day10.KISS;

public class BasicMonthlyFeeStrategy implements FeeStrategy {
    private static final double MONTHLY_FEE = 5;
    private static final double MIN_BALANCE_WAVIER = 500;

    @Override
    public double calculateFee(double balance) {
        if(balance<MIN_BALANCE_WAVIER){
            return MONTHLY_FEE;
        }
        return 0;
    }
}
