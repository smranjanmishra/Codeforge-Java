package com.ConCurrencyApp.ForkJoin;

import java.util.concurrent.RecursiveTask;

public class SumTask extends RecursiveTask<Integer> {
    private int arr[];
    private int start, end;

    public SumTask(int[] arr, int start, int end) {
        this.arr = arr;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Integer compute() {
        if(start == end - 1) {
            return arr[start];
        }
        else {
            int mid = start + (end - start)/2;

            SumTask left = new SumTask(arr, start, mid);
            SumTask right= new SumTask(arr, mid, end);

            left.fork();
            right.fork();
            return left.join() + right.join();
        }
    }
}
