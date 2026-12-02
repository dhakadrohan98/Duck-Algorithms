package org.codeship.multithreading.ReentrantLock;

import java.util.concurrent.locks.ReentrantLock;

public class SharedResource {

    boolean isAvailable = false;

    //Restrict more than 1 thread created using same object to use this method
    public void producer(ReentrantLock reentrantLock) {
        try {
            reentrantLock.lock();
            System.out.println("Lock acquired by: " + Thread.currentThread().getName());
            //do some work
            isAvailable = true;
            Thread.sleep(4000);
        } catch (Exception e) {
            //
        } finally {
            reentrantLock.unlock();
            System.out.println("Lock is released by " + Thread.currentThread().getName());
        }
    }

}
