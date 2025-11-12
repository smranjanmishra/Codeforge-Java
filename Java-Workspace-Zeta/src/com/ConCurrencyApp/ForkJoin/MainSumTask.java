package com.ConCurrencyApp.ForkJoin;

import java.util.concurrent.ForkJoinPool;

public class MainSumTask {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        ForkJoinPool pool = new ForkJoinPool();

        SumTask sumTask = new SumTask(numbers, 0, numbers.length);

        int result = pool.invoke(sumTask);
        System.out.println("Sum of array is " + result);
    }
}
