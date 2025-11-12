package org.zeta;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {

        // Load Spring context from Java configuration class
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Retrieve the bean
        // HelloWorld is created and injected by Spring here
        HelloWorld hello = context.getBean(HelloWorld.class);

        //Displaying the message
        hello.displayMessage();
    }
}
