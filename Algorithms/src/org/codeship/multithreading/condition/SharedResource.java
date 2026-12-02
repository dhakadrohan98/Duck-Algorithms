package org.codeship.multithreading.condition;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class SharedResource {

    boolean isAvailable = false;
    ReentrantLock lock = new ReentrantLock();
    //condition object is created on the reentrant lock instance.
    Condition condition = lock.newCondition();

    public void produce() {
        try {
            lock.lock();
            System.out.println("Producer has acquired lock: " + Thread.currentThread().getName());
            if(isAvailable) {
                //already thread has produced some data, thread has to wait for the data consumption by a consumer thread
                System.out.println("Producer thread is waiting- " + Thread.currentThread().getName());
                condition.await();
            }
            Thread.sleep(2000);
            isAvailable = true;
            condition.signal();
        } catch (Exception e) {

        } finally {
            lock.unlock();
            System.out.println("Producer has released the lock: " + Thread.currentThread().getName());
        }
    }

    public void consume() {
        try {
            Thread.sleep(4000);
            lock.lock();
            System.out.println("Consumer has acquired lock: " + Thread.currentThread().getName());
            if(!isAvailable) {
                //already thread has produced some data, thread has to wait for the data consumption by consumer thread
                System.out.println("Consumer thread is waiting- " + Thread.currentThread().getName());
                condition.await();
            }
            isAvailable = false;
            condition.signal();
        } catch (Exception e) {

        } finally {
            lock.unlock();
            System.out.println("Consumer has released the lock- " + Thread.currentThread().getName());
        }
    }
}
