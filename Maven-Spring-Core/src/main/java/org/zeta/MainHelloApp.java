package org.zeta;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainHelloApp {
    public static void main(String[] args) {
        // Load the Spring configuration file
        // Create spring core container
        ApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml");
        // Get bean from context
        // HelloWorld is a business bean / dependency / component
        HelloWorld obj = (HelloWorld) context.getBean("helloWorld");

        // Call method on bean
        obj.displayMessage();
    }
}