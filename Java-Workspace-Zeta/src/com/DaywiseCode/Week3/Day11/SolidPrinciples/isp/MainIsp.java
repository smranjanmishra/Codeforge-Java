package com.DaywiseCode.Week3.Day11.SolidPrinciples.isp;

public class MainIsp {
    public static void main(String[] args) {
        Cashier cashier = new Cashier();
        LoanOfficer loanOfficer = new LoanOfficer();
        LogisticManager  logisticManager = new LogisticManager();

        cashier.createNewAccount();
        cashier.processCustomerDeposit();

        loanOfficer.approveLoanApplication();

        logisticManager.manageATMRefill();
    }
}
