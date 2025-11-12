package com.DaywiseCode.Week3.Day11.SolidPrinciples.srp;

public class MainSrp {
    public static void main(String[] args) {

        BankAccountSrp bankAccountSrp = new BankAccountSrp("MBNK654123", 150000.00);
        StatementPrinter statementPrinter = new StatementPrinter();
        bankAccountSrp.deposit(20000.00);
        statementPrinter.printStatement(bankAccountSrp);
    }
}
