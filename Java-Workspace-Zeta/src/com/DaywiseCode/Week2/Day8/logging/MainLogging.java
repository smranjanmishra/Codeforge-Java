package com.DaywiseCode.Week2.Day8.logging;

import java.util.logging.Level;
import java.util.logging.Logger;

public class MainLogging {
    public static void main(String[] args) {
        Logger logger = Logger.getLogger(MainLogging.class.getName());
        logger.log(Level.parse("This is an info message"), "INFO");
        logger.log(Level.parse("This is a warning message"), "WARNING");
        logger.log(Level.parse("This is an error message"), "ERROR");
    }
}
