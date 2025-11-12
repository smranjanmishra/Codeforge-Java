package com.oops.encapsulations;

public class Person {
    String name;
    int age;
    String desg;

    public Person(String name, int age, String desg) {
        this.name = name;
        this.age = age;
        this.desg = desg;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDesg() {
        return desg;
    }

    public void setDesg(String desg) {
        this.desg = desg;
    }
}
