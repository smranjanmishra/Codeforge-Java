package com.DaywiseCode.Week1.Day4.forkjoin;

import java.util.concurrent.RecursiveTask;

public class SumTask extends RecursiveTask<Integer> {
    private int[] arr;
    private int start,end;

    public SumTask(int[] arr, int start, int end) {
        this.start = start;
        this.arr = arr;
        this.end = end;
    }

    @Override
    protected Integer compute(){ // Abstract method - Overriding
        if(start == end -1){
            // smallest task : single element
            return arr[start];
        } else{
            int mid = (start + end) /2;
            // Divide and Conquer
            // 1. Dividing into two objects
            SumTask left = new SumTask(arr, start, mid);
            SumTask right = new SumTask(arr,mid,end);

            // 2. Conquering the objects - Fork subtasks
            left.fork();
            right.fork();
            // 3. join results
            return left.join() + right.join();

        }

    }
}
