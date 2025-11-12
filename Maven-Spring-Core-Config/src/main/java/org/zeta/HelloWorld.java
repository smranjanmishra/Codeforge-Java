package org.zeta;

public class HelloWorld {
    private String message;

    public HelloWorld(String message) {
        this.message = message;
    }

    public void displayMessage() {
        System.out.println(this.message);
    }
}
