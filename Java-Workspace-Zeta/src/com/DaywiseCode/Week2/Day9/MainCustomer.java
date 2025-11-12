package com.DaywiseCode.Week2.Day9;

public class MainCustomer {
    public static void main(String[] args) {
        Customer customer1 = new Customer(1, "Soumya", 7282);
        customer1.showDetails();
        System.out.println(Customer.tollFreeNumber);
        System.out.println(customer1.billAmount);
    }
}
