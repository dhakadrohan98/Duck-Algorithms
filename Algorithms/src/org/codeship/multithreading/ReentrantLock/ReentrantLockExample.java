package org.codeship.multithreading.ReentrantLock;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockExample {

    public static void main(String[] args) {
        ReentrantLock reentrantLock = new ReentrantLock();

        SharedResource resource1 = new SharedResource();
        Thread th1 = new Thread(() -> {
            resource1.producer(reentrantLock);
        });

        SharedResource resource2 = new SharedResource();
        Thread th2 = new Thread(() -> {
            resource2.producer(reentrantLock);
        });

        th1.start();
        th2.start();
    }
}
