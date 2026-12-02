package org.codeship.multithreading.Sempahore;

import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReadWriteLock;

public class SharedResource {

    boolean isAvailable = false;
    Semaphore lock = new Semaphore(2);

    //Restrict more than 1 thread created using same object to use this method
    public void producer() {
        //code section should be for read purpose only
        try {
            lock.acquire();
            System.out.println("Lock acquired by: " + Thread.currentThread().getName());
            isAvailable = true;
            System.out.println("isAvailable- " + isAvailable);
            Thread.sleep(4000);
        } catch (Exception e) {
            //
        } finally {
            lock.release();
            System.out.println("Lock is released by " + Thread.currentThread().getName());
        }
    }

}
