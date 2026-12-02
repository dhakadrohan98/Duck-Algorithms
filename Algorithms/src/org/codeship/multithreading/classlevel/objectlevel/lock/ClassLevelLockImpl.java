package org.codeship.multithreading.classlevel.objectlevel.lock;

public class ClassLevelLockImpl {

    public static void main(String[] args) {
        //Class level lock on doSomeTask() method
        SharedResource resource1 = new SharedResource();
        Thread th1 = new Thread(() -> {
            resource1.doSomeTask();
        });

        SharedResource resource2 = new SharedResource();
        Thread th2 = new Thread(() -> {
            resource2.doSomeTask();
        });

        th1.start();
        th2.start();
    }
}
