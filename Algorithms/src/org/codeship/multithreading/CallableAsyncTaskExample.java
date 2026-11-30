package org.codeship.multithreading;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class CallableAsyncTaskExample {

    public static void main(String[] args) {
        ThreadPoolExecutor poolExecutor = new ThreadPoolExecutor(1,
                2,
                1,
                TimeUnit.HOURS, new ArrayBlockingQueue<>(5),
                Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy());

        //use case 1- Runnable & return no result
        Future<?> futureObj1 = poolExecutor.submit(() -> {
            System.out.println("Task1 with runnable");
        });
        //Runnable returns nothing
        try {
            Object object = futureObj1.get();
            System.out.println(object == null);
        } catch (Exception e) {
            //
        }

        //use case2- Runnable and return the result
        List<Integer> list = new ArrayList<>();
        Future<List<Integer>> futureObj2 = poolExecutor.submit(() -> {
            System.out.println("Task2 with runnable & return the result");
            list.add(100);
        }, list);

        try {
            List<Integer> resultOfFutureObj2 = futureObj2.get();
            System.out.println(resultOfFutureObj2);
        } catch (Exception e) {
            //
        }

        //use case3- Calable
        Future<List<Integer>> futureObj3 = poolExecutor.submit(() -> {
            List<Integer> list2 = new ArrayList<>();
            list2.add(200);
            System.out.println("Task3 with callable");
            return list2;
        });

        try {
            List<Integer> resultOfFutureObj3  = futureObj3.get();
            System.out.println(resultOfFutureObj3);
        } catch (Exception e) {
            //
        }

    }
}
