package org.codeship.multithreading;

import java.util.concurrent.*;

public class CompleteableFutureVariousMethodsExample {

    public static void main(String[] args) {
        try {
            ThreadPoolExecutor poolExecutor = new ThreadPoolExecutor(2,
                    3,
                    1,
                    TimeUnit.HOURS,
                    new ArrayBlockingQueue<>(3),
                    Executors.defaultThreadFactory(),
                    new ThreadPoolExecutor.AbortPolicy());

            System.out.println("--------------------1. thenApply() & thenApplyAsync()-------------");
            //2. thenApply() & thenApplyAsync() method impl
            CompletableFuture<String> completableFutureObj1 = CompletableFuture.supplyAsync(() -> {
                String str = "Task1 is running through supplyAsync method- " + Thread.currentThread().getName();
                return str;
            }, poolExecutor).thenApply((val) -> {
                return val + " .Continue further execution through thenApply() method and it will use any available thread from custom pool executor: " +
                        Thread.currentThread().getName();
            });

            System.out.println(completableFutureObj1.get());
            System.out.println();

            System.out.println("--------------------2. Chaining of thenApplyAsync() method-------");
            CompletableFuture<String> completableFutureObj2 = CompletableFuture.supplyAsync(() -> {
                        String str = "Task2 is running through supplyAsync method- " + Thread.currentThread().getName();
                        return str;
                    }, poolExecutor)
                    .thenApplyAsync((val) -> {
                        return val + " .1Continue further execution through thenApplyAsync-1() method and current thread: " +
                                Thread.currentThread().getName();
                    }, poolExecutor)
                    .thenApplyAsync((val) -> {
                        return val + " .2Continue further execution through thenApplyAsync-2() method and current thread: " +
                                Thread.currentThread().getName();
                    }, poolExecutor)
                    .thenApplyAsync((val) -> {
                        return val + " .3Continue further execution through thenApplyAsync-3() method and current thread: " +
                                Thread.currentThread().getName();
                    }, poolExecutor);

            System.out.println(completableFutureObj2.get());
            System.out.println();

            System.out.println("--------------------3.1 thenCompose()-------------------");
            //3.1 thenCompose() method impl
            CompletableFuture<String> completableFutureObj3 = CompletableFuture.supplyAsync(() -> {
                String str = "Task3 is running through supplyAsync() method- " + Thread.currentThread().getName();
                return str;
            }, poolExecutor);


            completableFutureObj3 = completableFutureObj3.thenCompose((val) -> {
                return CompletableFuture.supplyAsync(() -> {
                    return val + ". Continue further execution through thenCompose() method: " + Thread.currentThread().getName();
                }, poolExecutor);

            });

            System.out.println(completableFutureObj3.get());
            System.out.println();

            System.out.println("--------------------3.2 thenComposeAsync()-------------");
            //3.2 thenComposeAsync() method impl
            CompletableFuture<String> completableFutureObj4 = CompletableFuture.supplyAsync(() -> {
                String str = "Task4 is running through supplyAsync() method- " + Thread.currentThread().getName();
                return str;
            }, poolExecutor);

            completableFutureObj4 = completableFutureObj4.thenComposeAsync((val) -> {
                return CompletableFuture.supplyAsync(() ->
                        val + ". Continue further execution through thenComposeAsync() method: " + Thread.currentThread().getName());
            });

            System.out.println(completableFutureObj4.get());


        } catch (Exception e) {
            //
        }

    }
}
