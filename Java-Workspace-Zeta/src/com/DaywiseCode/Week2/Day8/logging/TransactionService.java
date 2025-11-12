package com.DaywiseCode.Week2.Day8.logging;
import java.util.logging.Logger;

public class TransactionService {

    public static final Logger logger = Logger.getLogger(TransactionService.class.getName());

    public void transfer(String fromAcc, String toAcc, double amount){
        logger.info("initialize transfer " + amount + " from " + fromAcc + " to " + toAcc);

        if(amount<=0){
            logger.warning("Transfer amount must be greater than zero");
        }

        try{
            throw new RuntimeException("Ypur banker facing a server issue");
        } catch (RuntimeException e){
            logger.severe("Transfer failed " + e.getMessage());
        }
    }
}
