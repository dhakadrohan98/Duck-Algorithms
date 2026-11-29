package org.codeship.multithreading;

import java.util.concurrent.*;

public class ThreadPoolExecutorImpl {

    public static void main(String[] args) {
        ThreadPoolExecutor poolExecutor = new ThreadPoolExecutor(2,
                4,
                10,
                TimeUnit.MINUTES,
                new ArrayBlockingQueue<>(2),
                new CustomThreadFactory(),
                new CustomRejectedExecutionHandlder());

        poolExecutor.allowCoreThreadTimeOut(true);

        for (int i = 1; i <= 8; i++) {
            poolExecutor.submit(() -> {
                try {
                    Thread.sleep(3000);
                } catch (Exception e) {
                    //System.out.println(e.getMessage());
                }
                System.out.println("Task is executed by " + Thread.currentThread().getName());
            });
        }
        poolExecutor.shutdown();
    }
}

class CustomRejectedExecutionHandlder implements RejectedExecutionHandler {

    @Override
    public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
        //logging rejected task
        System.out.println("Rejected task- " + r.toString());
    }
}

class CustomThreadFactory implements ThreadFactory {

    @Override
    public Thread newThread(Runnable r) {
        Thread th = new Thread(r);
        th.setPriority(Thread.NORM_PRIORITY);
        th.setDaemon(false);
        return th;
    }
}


