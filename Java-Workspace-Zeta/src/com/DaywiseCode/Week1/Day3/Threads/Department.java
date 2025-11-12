package com.DaywiseCode.Week1.Day3.Threads;

public class Department extends Thread{
    String name;
    Department(String name){
        this.name = name;
    }

    @Override
    public void run(){
        //over ride the run method in thread class
        System.out.println("Thread " + getName() +  " is started");

        for(int counter = 1; counter<=5; counter++){
            System.out.println("Dept Name :" + name + "Task - :" + counter);
            try{
                Thread.sleep(500); //thread waits for 500ms
            } catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
