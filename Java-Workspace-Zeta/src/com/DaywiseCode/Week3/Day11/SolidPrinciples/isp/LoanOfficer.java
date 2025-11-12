package com.DaywiseCode.Week3.Day11.SolidPrinciples.isp;

public class LoanOfficer implements IAccountService, ILoanProcessor {
    @Override
    public void processCustomerDeposit() {
        // Loan officers may handle specialized deposits
        System.out.println("Loan Officer: Processing specialized deposit.");
    }
    @Override
    public void createNewAccount() {
        System.out.println("Loan Officer: Opening premium account.");
    }
    @Override
    public void approveLoanApplication() {
        System.out.println("Loan Officer: Approving loan application.");
    }
}