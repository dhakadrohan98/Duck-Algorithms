package org.codeship.multithreading.classlevel.objectlevel.lock;

public class ObjectLockImpl {

    public static void main(String[] args) {
        //Object lock and simulating locks via creating two diff objects will acquire the lock at the same time
        //and will release also at the same time
        SharedResource resource1 = new SharedResource();
        Thread th1 = new Thread(() -> {
            resource1.producer();
        });

        SharedResource resource2 = new SharedResource();
        Thread th2 = new Thread(() -> {
            resource2.producer();
        });

//        SharedResource resource2 = new SharedResource();
//        Thread th2 = new Thread(() -> {
//            resource1.producer();
//        });

        th1.start();
        th2.start();

    }
}
