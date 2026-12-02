package org.codeship.multithreading.ReadWriteLock;

import java.util.concurrent.locks.ReadWriteLock;

public class SharedResource {

    boolean isAvailable = false;

    //Restrict more than 1 thread created using same object to use this method
    public void produce(ReadWriteLock lock) {
        //code section should be for read purpose only
        try {
            lock.readLock().lock();
            System.out.println("Lock acquired by: " + Thread.currentThread().getName());
            System.out.println("Is available from produce() method: " + isAvailable);
            Thread.sleep(8000);
        } catch (Exception e) {
            //
        } finally {
            lock.readLock().unlock();
            System.out.println("Lock is released by " + Thread.currentThread().getName());
        }
    }

    public void consume(ReadWriteLock lock) {
        //code section should be for read & write purpose only
        try {
            //code section should be for read & write purpose only
            lock.writeLock().lock();
            System.out.println("Lock acquired by: " + Thread.currentThread().getName());
            isAvailable = true;
            System.out.println("Is available from consume method: " + isAvailable);
            Thread.sleep(8000);
        } catch (Exception e) {
            //
        } finally {
            lock.writeLock().unlock();
            System.out.println("Lock is released by " + Thread.currentThread().getName());
        }
    }

}
