package org.codeship.multithreading.classlevel.objectlevel.lock;

public class ClassLevelLockImpl_2 {

    public static void main(String[] args) {
        Thread th1 = new Thread(() -> {
            SharedResource.performTask();
        });

        Thread th2 = new Thread(() -> {
            SharedResource.performTask();
        });

        th1.start();
        th2.start();
    }
}
