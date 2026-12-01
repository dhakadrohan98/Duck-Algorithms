package org.codeship.multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class ShutDownAndAwaitTermination {

    public static void main(String[] args) {
        ExecutorService poolExecutorObj = Executors.newFixedThreadPool(5);
        poolExecutorObj.submit(() -> {
                try {
                    Thread.sleep(5000);
                } catch (Exception e) {
                    //
                }
                System.out.println("New task is submitted");
            });

        poolExecutorObj.shutdown();

        try {
            boolean isTerminated = poolExecutorObj.awaitTermination(3, TimeUnit.SECONDS);
            System.out.println("Is current executorPool terminated " + isTerminated);
        } catch (Exception e) {
            //
        }

        System.out.println("Main thread has completed tasks");
    }
}
