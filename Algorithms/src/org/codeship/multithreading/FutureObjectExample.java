package org.codeship.multithreading;

import java.util.concurrent.*;

public class FutureObjectExample {

    public static void main(String[] args) {
        ThreadPoolExecutor poolExecutor = new ThreadPoolExecutor(1,
                2,
                1,
                TimeUnit.HOURS, new ArrayBlockingQueue<>(5),
                Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy());

        Future<?> futureObj = poolExecutor.submit(() -> {
          try {
              Thread.sleep(7000);
              System.out.println("this is the task, which thread will execute");
          } catch (Exception e) {
              //exception
          }
        });

        System.out.println("is Done- " + futureObj.isDone());
        //get method call with timed waiting to retrieve the result
        try {
            futureObj.get(2, TimeUnit.SECONDS);
        } catch (TimeoutException e) {
            System.out.println("Timeout exception happened");
        } catch (Exception e) {
            //
        }

        try {
            futureObj.get();
        } catch (Exception e) {
            //
        }

        System.out.println("Is Done: " + futureObj.isDone());
        System.out.println("is Cancelled: " + futureObj.isCancelled());
    }
}
