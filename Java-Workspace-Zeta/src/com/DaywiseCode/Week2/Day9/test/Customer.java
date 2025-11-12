package com.DaywiseCode.Week2.Day9.test;

public class Customer {
    private int id;
    private String name;
    private String email;

    public Customer(int id, String name, String email) {

        if (id <= 0) throw new IllegalArgumentException("Invalid Id");
        if(name == null || name.isEmpty()) throw new IllegalArgumentException("Name can not be empty");
        if (email == null || !email.contains("@")) throw new IllegalArgumentException("Invalid email");
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Name can not be empty");
        this.name = name;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) throw new IllegalArgumentException("Invalid email");
        this.email = email;
    }
}
