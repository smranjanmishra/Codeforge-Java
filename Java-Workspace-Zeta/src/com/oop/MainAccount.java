package com.oop;

public class MainAccount {
    public static void main(String[] args) {
        Account account = new Account(12345, 67897);
        System.out.println(account.getBalance());
        System.out.println(account.getAccNo());
        System.out.println(account);
    }
}
