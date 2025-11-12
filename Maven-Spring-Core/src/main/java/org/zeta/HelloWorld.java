package org.zeta;

public class HelloWorld {
    private String message;

    // Setter method for dependency injection
    public HelloWorld setMessage(String message) {
        this.message = message;
        return null;
    }

    // Method to print the message
    public void displayMessage() {
        System.out.println(this.message);
    }
}
